package com.tencent.qqmusic.mediaplayer;

import android.media.AudioTrack;
import android.os.Handler;
import com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent;
import com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import com.tencent.qqmusic.mediaplayer.util.WaitNotify;
import com.tencent.rtmp.TXLiveConstants;
import java.util.Stack;

/* loaded from: classes15.dex */
class StreamDecodeDataComponent extends BaseDecodeDataComponent {
    private static final int MAX_AUDIO_TRACK_BUFFER_TIME = 1;
    private static final int MIN_AUDIO_TRACK_BUFFER_TIMES = 1;
    private static final String TAG = "StreamDecodeDataComponent";
    private static final int USE_AUDIO_TRACK_TIME_THRESHOLD = 5000;
    private long mCurrentFrameCount;
    private boolean mNeedFlush;
    private final Stack<Integer> mSeekRecord;
    private int mTrackBufferSizeInByte;

    /* renamed from: com.tencent.qqmusic.mediaplayer.StreamDecodeDataComponent$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StreamDecodeDataComponent.this.getPlayerState() == 8) {
                Logger.w(StreamDecodeDataComponent.TAG, "[run] state changed to END during postRunnable!");
            } else {
                StreamDecodeDataComponent streamDecodeDataComponent = StreamDecodeDataComponent.this;
                streamDecodeDataComponent.mCallback.playerPrepared(streamDecodeDataComponent.mCorePlayer);
            }
        }
    }

    /* renamed from: com.tencent.qqmusic.mediaplayer.StreamDecodeDataComponent$2 */
    public class AnonymousClass2 implements WaitNotify.WaitListener {
        public AnonymousClass2() {
        }

        @Override // com.tencent.qqmusic.mediaplayer.util.WaitNotify.WaitListener
        public boolean keepWaiting() {
            return (StreamDecodeDataComponent.this.isPlaying() || StreamDecodeDataComponent.this.mCorePlayer.mIsExit) ? false : true;
        }
    }

    /* renamed from: com.tencent.qqmusic.mediaplayer.StreamDecodeDataComponent$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StreamDecodeDataComponent streamDecodeDataComponent = StreamDecodeDataComponent.this;
            streamDecodeDataComponent.mCallback.playerPaused(streamDecodeDataComponent.mCorePlayer);
        }
    }

    public StreamDecodeDataComponent(CorePlayer corePlayer, PlayerStateRunner playerStateRunner, AudioInformation audioInformation, PlayerCallback playerCallback, BaseDecodeDataComponent.HandleDecodeDataCallback handleDecodeDataCallback, Handler handler, int i16, IAudioListener iAudioListener, IAudioListener iAudioListener2) {
        super(corePlayer, playerStateRunner, audioInformation, playerCallback, handleDecodeDataCallback, handler, i16, iAudioListener, iAudioListener2);
        this.mSeekRecord = new Stack<>();
        this.mCurrentFrameCount = 0L;
        this.mNeedFlush = false;
    }

    private void addSeekRecord(int i16) {
        synchronized (this.mSeekRecord) {
            Logger.i(TAG, "add seek: " + i16);
            this.mSeekRecord.push(Integer.valueOf(i16));
        }
    }

    private boolean createAudioTrack() {
        int i16;
        int i17;
        int i18;
        int state;
        Logger.d(TAG, axiliary("createAudioTrack"));
        if (!this.mStateRunner.isEqual(3)) {
            Logger.e(TAG, "mState is not preparing");
            callExceptionCallback(91, 54);
            return false;
        }
        if (this.mInformation.getSampleRate() <= 0) {
            Logger.e(TAG, "mInformation.getSampleRate() failed");
            callExceptionCallback(91, 64);
            return false;
        }
        int channels = this.mInformation.getChannels();
        if (channels == 1) {
            i16 = 4;
        } else {
            int i19 = 12;
            if (channels != 2) {
                if (channels == 6) {
                    i19 = 252;
                } else if (channels == 8) {
                    i19 = TXLiveConstants.PUSH_EVT_ROOM_USERLIST;
                }
            }
            i16 = i19;
        }
        Logger.d(TAG, axiliary(this.mInformation.toString()));
        this.mTargetPlaySample = this.mInformation.getSampleRate();
        while (this.mTargetPlaySample > getMaxSupportSampleRate()) {
            this.mTargetPlaySample /= 2;
        }
        int bitDepth = this.mInformation.getBitDepth();
        int i26 = bitDepth == 0 ? 2 : bitDepth;
        if (isSupportHighBitDepth() && this.mInformation.getBitDepth() >= 3) {
            this.mTargetBitDepth = i26;
            this.isUseFloatForHighDepth = true;
            if (this.mTargetPlaySample != this.mInformation.getSampleRate()) {
                Logger.i(TAG, axiliary("will use float resampled pcm for Hi-Res, bitDept: " + this.mInformation.getBitDepth() + ", origin sample rate: " + this.mInformation.getSampleRate() + ", target sample rate: " + this.mTargetPlaySample));
            } else {
                Logger.i(TAG, axiliary("will use float pcm for Hi-Res, bitDept: " + this.mInformation.getBitDepth() + ", sample rate: " + this.mTargetPlaySample));
            }
        } else if (isSupportHighBitDepth() || this.mInformation.getBitDepth() < 3) {
            this.mTargetBitDepth = i26;
            Logger.i(TAG, axiliary("will use byte pcm resampled, bitDept: " + this.mInformation.getBitDepth() + ", origin sample rate: " + this.mInformation.getSampleRate() + ", target sample rate: " + this.mTargetPlaySample));
        } else {
            this.mTargetBitDepth = 2;
            if (this.mTargetPlaySample != this.mInformation.getSampleRate()) {
                Logger.i(TAG, axiliary("will use byte pcm resampled and bitDept converted, origin bitDept: " + this.mInformation.getBitDepth() + ", target bitDept: " + this.mTargetBitDepth + ", origin sample rate: " + this.mInformation.getSampleRate() + ", target sample rate: " + this.mTargetPlaySample));
            } else {
                Logger.i(TAG, axiliary("will use byte pcm with bitDept converted, origin bitDept: " + this.mInformation.getBitDepth() + ", target bitDept: " + this.mTargetBitDepth));
            }
        }
        int i27 = i26 == 1 ? 3 : (i26 != 2 && this.isUseFloatForHighDepth) ? 4 : 2;
        int minPcmBufferSize = (int) this.mHandleDecodeDataCallback.getMinPcmBufferSize();
        int minBufferSize = getMinBufferSize(this.mTargetPlaySample, i16, i27, channels, i26);
        Logger.i(TAG, axiliary("[createAudioTrack] playback_bufsize:" + minBufferSize + " decoderBufsizeInByte:" + minPcmBufferSize));
        int i28 = this.mLeastCommonMultiple;
        if (i28 > 1) {
            minBufferSize = getLcm(i28, minBufferSize);
        }
        if (minBufferSize > minPcmBufferSize) {
            minPcmBufferSize = minBufferSize;
        }
        this.mBuffSize = minPcmBufferSize;
        Logger.i(TAG, axiliary(String.format("playback_bufsize: %d, mBuffSize: %d, mTargetPlaySample: %d, playChannel: %d, pcmEncoding: %d", Integer.valueOf(minBufferSize), Integer.valueOf(this.mBuffSize), Long.valueOf(this.mTargetPlaySample), Integer.valueOf(channels), Integer.valueOf(i27))));
        int iMax = Math.max((int) (Math.floor((((this.mTargetPlaySample * 1) * channels) * 2) / minBufferSize) + 1.0d), 1);
        Logger.d(TAG, axiliary("times: " + iMax + ", MIN_AUDIO_TRACK_BUFFER_TIMES: 1"));
        int i29 = iMax;
        while (i29 >= 1) {
            int i36 = minBufferSize * i29;
            try {
                this.mTrackBufferSizeInByte = i36;
                i17 = i26;
                i18 = i16;
            } catch (Throwable th6) {
                th = th6;
                i17 = i26;
                i18 = i16;
            }
            try {
                setAudioTrack(BaseDecodeDataComponent.instantiateAudioTrackCompat(this.mAudioStreamType, (int) this.mTargetPlaySample, i16, i27, i36, 1));
                Logger.i(TAG, axiliary("[createAudioTrack] new AudioTrack, sampleRate: " + this.mTargetPlaySample + ", channels: " + i18 + ", bitDepth: " + i17 + ", buffer: " + this.mTrackBufferSizeInByte));
                state = this.mAudioTrack.getState();
            } catch (Throwable th7) {
                th = th7;
                Logger.e(TAG, th);
                i29 -= 2;
                i26 = i17;
                i16 = i18;
            }
            if (state == 1) {
                Logger.i(TAG, axiliary("new AudioTrack succeed"));
                break;
            }
            Logger.e(TAG, axiliary("audioTrack create fail!!! state = " + state));
            this.mAudioTrack.release();
            i29 -= 2;
            i26 = i17;
            i16 = i18;
        }
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack == null || audioTrack.getState() != 1) {
            this.mCreateAudioTrackFail = true;
            Logger.e(TAG, axiliary("create audioTrack fail mCreateAudioTrackFail = true"));
            setAudioTrack(null);
            callExceptionCallback(92, 66);
            return false;
        }
        Logger.d(TAG, axiliary("create audioTrack success times = " + i29));
        this.mStateRunner.setAudioTrack(this.mAudioTrack);
        return true;
    }

    private long getCalcBitMinSize(AudioInformation audioInformation) {
        if (audioInformation != null) {
            return (long) ((((audioInformation.getSampleRate() * audioInformation.getChannels()) * audioInformation.getBitDepth()) * 5.0f) / 1000.0f);
        }
        return 0L;
    }

    private int getGcd(int i16, int i17) {
        while (true) {
            int i18 = i17;
            int i19 = i16;
            i16 = i18;
            if (i16 <= 0) {
                return i19;
            }
            i17 = i19 % i16;
        }
    }

    private int getLcm(int i16, int i17) {
        return (i16 * i17) / getGcd(i16, i17);
    }

    private BufferInfo initTempBufferInfoIfNeeded(BufferInfo bufferInfo, int i16) {
        if (bufferInfo != null) {
            return bufferInfo;
        }
        BufferInfo bufferInfo2 = new BufferInfo();
        bufferInfo2.setByteBufferCapacity(i16);
        return bufferInfo2;
    }

    private FloatBufferInfo initTempFloatBufferInfoIfNeeded(FloatBufferInfo floatBufferInfo, int i16) {
        if (floatBufferInfo != null) {
            return floatBufferInfo;
        }
        FloatBufferInfo floatBufferInfo2 = new FloatBufferInfo();
        floatBufferInfo2.setFloatBufferCapacity(i16);
        return floatBufferInfo2;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    public void flush() {
        this.mNeedFlush = true;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    public int getAudioStreamType() {
        return 3;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    public long getCurPosition() {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack == null || audioTrack.getState() == 0) {
            return this.mCurPosition;
        }
        AudioInformation audioInformation = this.mInformation;
        if (audioInformation == null) {
            return this.mCurPosition;
        }
        long actualTime = this.mAudioEffectListener.getActualTime(BaseDecodeDataComponent.getAudioTrackPosition(this.mCurrentFrameCount, audioTrack));
        long channels = audioInformation.getChannels() * this.mTargetBitDepth * audioInformation.getPlaySample();
        long curPositionByDecoder = this.mHandleDecodeDataCallback.getCurPositionByDecoder() - Math.max(0L, channels > 0 ? (this.mTrackBufferSizeInByte / channels) * 1000 : 0L);
        if (curPositionByDecoder < 0) {
            this.mCurPosition = actualTime;
        } else if (actualTime <= 0 || Math.abs(actualTime - curPositionByDecoder) >= 5000) {
            this.mCurPosition = curPositionByDecoder;
        } else {
            this.mCurPosition = actualTime;
        }
        return this.mCurPosition;
    }

    /* JADX WARN: Removed duplicated region for block: B:479:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0709  */
    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleDecodeData() throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 1934
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.StreamDecodeDataComponent.handleDecodeData():void");
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    public void pause(boolean z16) throws IllegalStateException {
        AudioTrack audioTrack;
        super.pause(z16);
        if (!z16 || (audioTrack = this.mAudioTrack) == null) {
            return;
        }
        try {
            if (audioTrack.getState() != 1 || audioTrack.getPlayState() == 2) {
                return;
            }
            audioTrack.pause();
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    public void release() {
        super.release();
        this.mCurrentFrameCount = 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    public void seek(int i16) {
        addSeekRecord(i16);
        refreshTimeAndNotify(i16);
    }

    @Override // com.tencent.qqmusic.mediaplayer.BaseDecodeDataComponent
    public void setAudioStreamType(int i16) {
        if (i16 == this.mAudioStreamType) {
            return;
        }
        try {
            this.mAudioStreamType = i16;
            AudioTrack audioTrack = this.mAudioTrack;
            if (audioTrack != null) {
                AudioTrack audioTrackInstantiateAudioTrackCompat = BaseDecodeDataComponent.instantiateAudioTrackCompat(i16, audioTrack.getSampleRate(), this.mAudioTrack.getChannelConfiguration(), this.mAudioTrack.getAudioFormat(), this.mTrackBufferSizeInByte, 1);
                Logger.i(TAG, axiliary("[setAudioStreamType] new AudioTrack, sampleRate: " + this.mAudioTrack.getSampleRate() + ", channels: " + this.mAudioTrack.getChannelConfiguration() + ", bitDepth: " + this.mAudioTrack.getAudioFormat() + ", buffer: " + this.mTrackBufferSizeInByte));
                int playState = this.mAudioTrack.getPlayState();
                if (playState == 3) {
                    pause(false);
                }
                this.mAudioTrack.release();
                setAudioTrack(audioTrackInstantiateAudioTrackCompat);
                this.mStateRunner.setAudioTrack(this.mAudioTrack);
                if (playState == 3) {
                    play();
                }
            }
        } catch (IllegalArgumentException | IllegalStateException e16) {
            Logger.e(TAG, "failed in setting audio stream type to :" + i16, e16);
        }
    }
}

package com.tencent.tav.player;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.tav.core.AssetExtension;
import com.tencent.tav.core.AudioCompositionDecoderTrack;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.decoder.logger.Logger;

/* loaded from: classes13.dex */
public class PlayerThreadAudio implements Handler.Callback {
    private static final String TAG = "PlayerThreadAudio";
    private AudioCompositionDecoderTrack audioDecoderTrack;
    private AudioTrackWrapper mAudioTrack;
    private boolean mLooper;
    private Handler mMainHandler;
    private Handler mPlayHandler;
    private HandlerThread mThread;
    private Handler mVideoHandler;
    public volatile CMSampleState currentPlayingState = new CMSampleState();
    public volatile long lastSyncMessgeId = -1;
    private int mStatus = 1;
    private float rate = 1.0f;
    private float volume = 1.0f;

    public PlayerThreadAudio(AudioCompositionDecoderTrack audioCompositionDecoderTrack, Handler handler, Handler handler2) {
        this.audioDecoderTrack = audioCompositionDecoderTrack;
        this.mMainHandler = handler;
        this.mVideoHandler = handler2;
        initThread();
    }

    private void actionPrepare() throws IllegalStateException {
        if (this.audioDecoderTrack != null) {
            updateStatus(2);
            releaseAudioTrack();
        }
    }

    private String catLog(int i16) {
        return (String) PlayerThread.map.e(i16, null);
    }

    private void initThread() {
        HandlerThread handlerThread = new HandlerThread("PlayerAudioThread");
        this.mThread = handlerThread;
        handlerThread.start();
        this.mPlayHandler = new Handler(this.mThread.getLooper(), this);
    }

    private void pause() {
        if (this.mStatus == 2) {
            this.mLooper = false;
            this.currentPlayingState = new CMSampleState();
            removePendingMessage(12);
        }
    }

    private void play(Object obj) {
        if (this.mStatus == 1) {
            return;
        }
        this.mLooper = true;
        if ((obj instanceof CMTime) && Math.abs(((CMTime) obj).getTimeUs() - this.currentPlayingState.getTime().getTimeUs()) > 100000) {
            seekTo(obj);
        }
        if (this.mStatus == 3) {
            updateStatus(2);
        }
        sendMessage(12, AssetExtension.SCENE_PLAY, System.currentTimeMillis());
    }

    private void playerFinish() {
        this.currentPlayingState = new CMSampleState();
        this.audioDecoderTrack.seekTo(CMTime.CMTimeZero, false, true);
        this.mLooper = false;
        updateStatus(3);
        removePendingMessage(12);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void readSample() throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tav.player.PlayerThreadAudio.readSample():void");
    }

    private void release() throws IllegalStateException {
        releaseAudioTrack();
        removePendingMessage(new int[0]);
        updateStatus(1);
        try {
            try {
                Logger.e(TAG, "quit: PlayerThreadAudio " + this);
                this.mThread.quit();
                this.mThread = null;
                synchronized (this.mVideoHandler) {
                    this.mVideoHandler.sendEmptyMessage(850);
                }
            } catch (Exception e16) {
                Logger.e(TAG, "release error-->", e16);
                synchronized (this.mVideoHandler) {
                    this.mVideoHandler.sendEmptyMessage(850);
                }
            }
            this.mPlayHandler = null;
            this.mVideoHandler = null;
        } catch (Throwable th6) {
            synchronized (this.mVideoHandler) {
                this.mVideoHandler.sendEmptyMessage(850);
                this.mPlayHandler = null;
                this.mVideoHandler = null;
                throw th6;
            }
        }
    }

    private void releaseAudioTrack() throws IllegalStateException {
        AudioTrackWrapper audioTrackWrapper = this.mAudioTrack;
        if (audioTrackWrapper != null) {
            audioTrackWrapper.stop();
            this.mAudioTrack.release();
            this.mAudioTrack = null;
        }
    }

    private void removePendingMessage(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.mPlayHandler.removeCallbacksAndMessages(null);
            return;
        }
        for (int i16 : iArr) {
            this.mPlayHandler.removeMessages(i16);
        }
    }

    private void scheduleNextWork() {
        sendMessage(12, "schedule next", System.currentTimeMillis());
    }

    private void seekTo(Object obj) {
        if (obj instanceof PlayerMessage) {
            obj = ((PlayerMessage) obj).bizMsg1;
        }
        if (obj instanceof CMTime) {
            CMTime cMTime = (CMTime) obj;
            this.currentPlayingState = new CMSampleState(cMTime);
            this.audioDecoderTrack.seekTo(cMTime, false, true);
        }
        AudioTrackWrapper audioTrackWrapper = this.mAudioTrack;
        if (audioTrackWrapper != null) {
            audioTrackWrapper.flush();
        }
    }

    private void setVolume(Object obj) {
        float fFloatValue = obj instanceof PlayerMessage ? ((Float) ((PlayerMessage) obj).bizMsg1).floatValue() : obj instanceof Float ? ((Float) obj).floatValue() : 1.0f;
        if (fFloatValue < 0.0f || fFloatValue > 1.0f) {
            return;
        }
        setVolumeToAudioTrack(fFloatValue);
    }

    private void setVolumeToAudioTrack(float f16) {
        this.volume = f16;
        AudioTrackWrapper audioTrackWrapper = this.mAudioTrack;
        if (audioTrackWrapper != null) {
            audioTrackWrapper.setVolume(f16);
        }
    }

    private void stop(boolean z16) throws IllegalStateException {
        if (z16) {
            removePendingMessage(12);
            this.mLooper = false;
            this.currentPlayingState = new CMSampleState();
        }
        updateStatus(1);
        releaseAudioTrack();
    }

    private void updateStatus(int i16) {
        this.mStatus = i16;
    }

    private void v(String str, String str2) {
        Logger.v(str, str2);
    }

    public CMTime getCurrentPlayingState() {
        return this.currentPlayingState.getTime();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj = message.obj;
        PlayerMessage playerMessage = obj == null ? null : (PlayerMessage) obj;
        Object obj2 = playerMessage != null ? playerMessage.bizMsg1 : null;
        StringBuilder sb6 = new StringBuilder("handleMessage() called with: msg = [");
        sb6.append(catLog(message.what));
        sb6.append(message.what);
        sb6.append("]--status-->");
        sb6.append(this.mStatus);
        sb6.append("--from-->");
        sb6.append(playerMessage != null ? playerMessage : null);
        sb6.append(" targetObj = ");
        sb6.append(obj2);
        v(TAG, sb6.toString());
        try {
            try {
                int i16 = message.what;
                if (i16 == -1) {
                    playerFinish();
                } else if (i16 != 12) {
                    switch (i16) {
                        case 1:
                            actionPrepare();
                            break;
                        case 2:
                            play(obj2);
                            break;
                        case 3:
                            pause();
                            break;
                        case 4:
                            stop(false);
                            break;
                        case 5:
                            seekTo(obj2);
                            break;
                        case 6:
                            release();
                            break;
                        case 7:
                            setVolume(obj2);
                            break;
                    }
                } else {
                    readSample();
                }
                if (playerMessage == null || TextUtils.isEmpty(playerMessage.form) || !playerMessage.form.startsWith("syncAudioStatus")) {
                    return true;
                }
                Logger.d(TAG, "handleMessage:  SyncMessageId = " + playerMessage.msgId + ", what = " + message.what);
                this.lastSyncMessgeId = playerMessage.msgId;
                return true;
            } catch (Exception e16) {
                Logger.e(TAG, "handleMessage: error", e16);
                if (playerMessage != null && !TextUtils.isEmpty(playerMessage.form) && playerMessage.form.startsWith("syncAudioStatus")) {
                    Logger.d(TAG, "handleMessage:  SyncMessageId = " + playerMessage.msgId + ", what = " + message.what);
                    this.lastSyncMessgeId = playerMessage.msgId;
                }
                return false;
            }
        } catch (Throwable th6) {
            if (playerMessage != null && !TextUtils.isEmpty(playerMessage.form) && playerMessage.form.startsWith("syncAudioStatus")) {
                Logger.d(TAG, "handleMessage:  SyncMessageId = " + playerMessage.msgId + ", what = " + message.what);
                this.lastSyncMessgeId = playerMessage.msgId;
            }
            throw th6;
        }
    }

    public boolean isFinished() {
        return 3 == this.mStatus && this.currentPlayingState.isInvalid();
    }

    public void sendMessage(int i16, Object obj, String str, long j16) {
        v(TAG, "sendMessage() called with: what = [" + catLog(i16) + "], obj = [" + obj + "], from = [" + str + "]");
        Handler handler = this.mPlayHandler;
        if (handler == null || this.mThread == null) {
            return;
        }
        if ((i16 == 3 || i16 == -1 || i16 == 5 || i16 == 6) && handler.hasMessages(12)) {
            this.mPlayHandler.removeMessages(12);
            sendMessage(12, "schedule next", System.currentTimeMillis());
        }
        this.mPlayHandler.obtainMessage(i16, new PlayerMessage(obj, str, j16)).sendToTarget();
    }

    public void sendMessageDelay(int i16, long j16, String str, long j17) {
        v(TAG, "sendMessageDelay() called with: what = [" + catLog(i16) + "], delay = [" + j16 + "], from = [" + str + "]");
        if (this.mPlayHandler != null) {
            Message message = new Message();
            message.what = i16;
            message.obj = new PlayerMessage(null, str, j17);
            this.mPlayHandler.sendMessageDelayed(message, j16);
        }
    }

    public void setRate(float f16) {
        this.rate = Math.abs(f16);
    }

    public void update(AudioCompositionDecoderTrack audioCompositionDecoderTrack) {
        this.audioDecoderTrack = audioCompositionDecoderTrack;
    }

    @Deprecated
    public void updateComposition(AudioCompositionDecoderTrack audioCompositionDecoderTrack) {
        sendMessage(4, "updateComposition", System.currentTimeMillis());
        sendMessage(1, audioCompositionDecoderTrack, "updateComposition", System.currentTimeMillis());
    }

    public void sendMessage(int i16, String str, long j16) {
        v(TAG, "sendMessage() called with: what = [" + catLog(i16) + "], from = [" + str + "]");
        Handler handler = this.mPlayHandler;
        if (handler == null || this.mThread == null) {
            return;
        }
        handler.obtainMessage(i16, new PlayerMessage(null, str, j16)).sendToTarget();
    }
}

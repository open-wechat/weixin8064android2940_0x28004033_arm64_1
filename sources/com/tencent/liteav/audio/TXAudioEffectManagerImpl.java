package com.tencent.liteav.audio;

import android.text.TextUtils;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

@JNINamespace("liteav::manager")
/* loaded from: classes14.dex */
public class TXAudioEffectManagerImpl implements TXAudioEffectManager {
    private static final int EFFECT_PLAYER_ID_TYPE = 2;
    private static final String TAG = "TXAudioEffectManagerImpl";
    private List<Integer> mEffectIdList = new ArrayList();
    private final MusicPlayObserver mMusicPlayObserver;
    private final MusicPreloadObserver mMusicPreloadObserver;
    private long mNativeAudioEffectMgr;

    public static class AudioBgmParams {
        private TXAudioEffectManager.AudioMusicParam mParams;

        public AudioBgmParams(TXAudioEffectManager.AudioMusicParam audioMusicParam) {
            this.mParams = audioMusicParam;
        }

        public long getEndTimeMS() {
            return this.mParams.endTimeMS;
        }

        public int getLoopCount() {
            return this.mParams.loopCount;
        }

        public String getPath() {
            return this.mParams.path;
        }

        public long getStartTimeMS() {
            return this.mParams.startTimeMS;
        }

        public boolean isPublish() {
            return this.mParams.publish;
        }
    }

    /* loaded from: classes3.dex */
    public static class MusicPlayObserver {
        private final HashMap<Long, TXAudioEffectManager.TXMusicPlayObserver> mObserverMap = new HashMap<>();

        public void addObserver(long j16, TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver) {
            if (tXMusicPlayObserver == null) {
                return;
            }
            synchronized (this) {
                this.mObserverMap.put(Long.valueOf(j16), tXMusicPlayObserver);
            }
        }

        public void onComplete(long j16, int i16) {
            TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver;
            synchronized (this) {
                tXMusicPlayObserver = this.mObserverMap.get(Long.valueOf(j16));
            }
            if (tXMusicPlayObserver != null) {
                tXMusicPlayObserver.onComplete((int) j16, i16);
            }
        }

        public void onPlayProgress(long j16, long j17, long j18) {
            TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver;
            synchronized (this) {
                tXMusicPlayObserver = this.mObserverMap.get(Long.valueOf(j16));
            }
            if (tXMusicPlayObserver != null) {
                tXMusicPlayObserver.onPlayProgress((int) j16, j17, j18);
            }
        }

        public void onStart(long j16, int i16) {
            TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver;
            synchronized (this) {
                tXMusicPlayObserver = this.mObserverMap.get(Long.valueOf(j16));
            }
            if (tXMusicPlayObserver != null) {
                tXMusicPlayObserver.onStart((int) j16, i16);
            }
        }

        public void removeObserver(long j16) {
            synchronized (this) {
                this.mObserverMap.remove(Long.valueOf(j16));
            }
        }
    }

    public static class MusicPreloadObserver {
        private TXAudioEffectManager.TXMusicPreloadObserver mObserver;

        public void onLoadError(long j16, int i16) {
            TXAudioEffectManager.TXMusicPreloadObserver tXMusicPreloadObserver = this.mObserver;
            if (tXMusicPreloadObserver != null) {
                tXMusicPreloadObserver.onLoadError((int) j16, i16);
            }
        }

        public void onLoadProgress(long j16, int i16) {
            TXAudioEffectManager.TXMusicPreloadObserver tXMusicPreloadObserver = this.mObserver;
            if (tXMusicPreloadObserver != null) {
                tXMusicPreloadObserver.onLoadProgress((int) j16, i16);
            }
        }

        public void setObserver(TXAudioEffectManager.TXMusicPreloadObserver tXMusicPreloadObserver) {
            this.mObserver = tXMusicPreloadObserver;
        }
    }

    public TXAudioEffectManagerImpl(long j16) {
        this.mNativeAudioEffectMgr = 0L;
        MusicPlayObserver musicPlayObserver = new MusicPlayObserver();
        this.mMusicPlayObserver = musicPlayObserver;
        MusicPreloadObserver musicPreloadObserver = new MusicPreloadObserver();
        this.mMusicPreloadObserver = musicPreloadObserver;
        this.mNativeAudioEffectMgr = j16;
        if (j16 != 0) {
            nativeSetMusicObserver(j16, musicPlayObserver);
            nativeSetPreloadObserver(this.mNativeAudioEffectMgr, musicPreloadObserver);
        }
    }

    private static long convertToEffectId(int i16) {
        return 8589934592L | i16;
    }

    private static native void nativeDestroy(long j16);

    private static native void nativeEnableVoiceEarMonitor(long j16, boolean z16);

    private static native long nativeGetMusicCurrentPosInMS(long j16, long j17);

    private static native long nativeGetMusicDurationInMS(long j16, String str);

    private static native int nativeGetMusicTrackCount(long j16, long j17);

    private static native void nativePausePlayMusic(long j16, long j17);

    private static native void nativePreloadMusic(long j16, long j17, AudioBgmParams audioBgmParams);

    private static native void nativeResumePlayMusic(long j16, long j17);

    private static native void nativeSeekMusicToPosInMS(long j16, long j17, long j18);

    private static native void nativeSetAllMusicVolume(long j16, int i16);

    private static native void nativeSetMusicObserver(long j16, MusicPlayObserver musicPlayObserver);

    private static native void nativeSetMusicPitch(long j16, long j17, float f16);

    private static native void nativeSetMusicPlayoutVolume(long j16, long j17, int i16);

    private static native void nativeSetMusicPublishVolume(long j16, long j17, int i16);

    private static native void nativeSetMusicScratchSpeedRate(long j16, long j17, float f16);

    private static native void nativeSetMusicSpeedRate(long j16, long j17, float f16);

    private static native void nativeSetMusicTrack(long j16, long j17, int i16);

    private static native void nativeSetPreloadObserver(long j16, MusicPreloadObserver musicPreloadObserver);

    private static native void nativeSetVoiceCaptureVolume(long j16, int i16);

    private static native void nativeSetVoiceChangerType(long j16, int i16);

    private static native void nativeSetVoiceEarMonitorVolume(long j16, int i16);

    private static native void nativeSetVoicePitch(long j16, double d16);

    private static native void nativeSetVoiceReverbType(long j16, int i16);

    private static native void nativeStartPlayMusic(long j16, long j17, AudioBgmParams audioBgmParams);

    private static native void nativeStopPlayMusic(long j16, long j17);

    public static TXAudioEffectManager.TXVoiceChangerType voiceChangerTypeFromInt(int i16) {
        return i16 == 0 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_0 : i16 == 1 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_1 : i16 == 2 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_2 : i16 == 3 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_3 : i16 == 4 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_4 : i16 == 5 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_5 : i16 == 6 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_6 : i16 == 7 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_7 : i16 == 8 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_8 : i16 == 9 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_9 : i16 == 10 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_10 : i16 == 11 ? TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_11 : TXAudioEffectManager.TXVoiceChangerType.TXLiveVoiceChangerType_0;
    }

    public static TXAudioEffectManager.TXVoiceReverbType voiceReverbTypeFromInt(int i16) {
        return i16 == 0 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_0 : i16 == 1 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_1 : i16 == 2 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_2 : i16 == 3 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_3 : i16 == 4 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_4 : i16 == 5 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_5 : i16 == 6 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_6 : i16 == 7 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_7 : i16 == 8 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_8 : i16 == 9 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_9 : i16 == 10 ? TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_10 : TXAudioEffectManager.TXVoiceReverbType.TXLiveVoiceReverbType_0;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void enableVoiceEarMonitor(boolean z16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeEnableVoiceEarMonitor(j16, z16);
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeDestroy(j16);
            this.mNativeAudioEffectMgr = 0L;
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public long getMusicCurrentPosInMS(int i16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            return nativeGetMusicCurrentPosInMS(j16, i16);
        }
        return 0L;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public long getMusicDurationInMS(String str) {
        if (TextUtils.isEmpty(str)) {
            LiteavLog.e(TAG, "getMusicDurationInMS invalid params");
            return 0L;
        }
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            return nativeGetMusicDurationInMS(j16, str);
        }
        return 0L;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public int getMusicTrackCount(int i16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            return nativeGetMusicTrackCount(j16, i16);
        }
        return 0;
    }

    public void pauseAudioEffect(int i16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativePausePlayMusic(j16, convertToEffectId(i16));
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void pausePlayMusic(int i16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativePausePlayMusic(j16, i16);
        }
    }

    public void playAudioEffect(TXAudioEffectManager.AudioMusicParam audioMusicParam) {
        if (audioMusicParam == null || TextUtils.isEmpty(audioMusicParam.path)) {
            LiteavLog.e(TAG, "startPlayMusic invalid params");
            return;
        }
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeStartPlayMusic(j16, convertToEffectId(audioMusicParam.f27776id), new AudioBgmParams(audioMusicParam));
            synchronized (this) {
                this.mEffectIdList.add(Integer.valueOf(audioMusicParam.f27776id));
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public boolean preloadMusic(TXAudioEffectManager.AudioMusicParam audioMusicParam) {
        if (audioMusicParam == null) {
            LiteavLog.e(TAG, "preloadMusic invalid params");
            return false;
        }
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 == 0) {
            return true;
        }
        nativePreloadMusic(j16, audioMusicParam.f27776id, new AudioBgmParams(audioMusicParam));
        return true;
    }

    public void resumeAudioEffect(int i16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeResumePlayMusic(j16, convertToEffectId(i16));
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void resumePlayMusic(int i16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeResumePlayMusic(j16, i16);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void seekMusicToPosInMS(int i16, int i17) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSeekMusicToPosInMS(j16, i16, i17);
        }
    }

    public void setAllAudioEffectsVolume(int i16) {
        if (this.mNativeAudioEffectMgr != 0) {
            synchronized (this) {
                Iterator<Integer> it = this.mEffectIdList.iterator();
                while (it.hasNext()) {
                    setAudioEffectVolume(it.next().intValue(), i16);
                }
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setAllMusicVolume(int i16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetAllMusicVolume(j16, i16);
        }
    }

    public void setAudioEffectVolume(int i16, int i17) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetMusicPlayoutVolume(j16, convertToEffectId(i16), i17);
            nativeSetMusicPublishVolume(this.mNativeAudioEffectMgr, convertToEffectId(i16), i17);
        }
    }

    public void setEffectObserver(int i16, TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver) {
        if (this.mNativeAudioEffectMgr != 0) {
            if (tXMusicPlayObserver != null) {
                this.mMusicPlayObserver.addObserver(convertToEffectId(i16), tXMusicPlayObserver);
            } else {
                this.mMusicPlayObserver.removeObserver(convertToEffectId(i16));
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicObserver(int i16, TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver) {
        if (this.mNativeAudioEffectMgr != 0) {
            if (tXMusicPlayObserver != null) {
                this.mMusicPlayObserver.addObserver(i16, tXMusicPlayObserver);
            } else {
                this.mMusicPlayObserver.removeObserver(i16);
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicPitch(int i16, float f16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetMusicPitch(j16, i16, f16);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicPlayoutVolume(int i16, int i17) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetMusicPlayoutVolume(j16, i16, i17);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicPublishVolume(int i16, int i17) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetMusicPublishVolume(j16, i16, i17);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicScratchSpeedRate(int i16, float f16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetMusicScratchSpeedRate(j16, i16, f16);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicSpeedRate(int i16, float f16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetMusicSpeedRate(j16, i16, f16);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicTrack(int i16, int i17) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetMusicTrack(j16, i16, i17);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setPreloadObserver(TXAudioEffectManager.TXMusicPreloadObserver tXMusicPreloadObserver) {
        if (this.mNativeAudioEffectMgr != 0) {
            this.mMusicPreloadObserver.setObserver(tXMusicPreloadObserver);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceCaptureVolume(int i16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetVoiceCaptureVolume(j16, i16);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceChangerType(TXAudioEffectManager.TXVoiceChangerType tXVoiceChangerType) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 == 0 || tXVoiceChangerType == null) {
            return;
        }
        nativeSetVoiceChangerType(j16, tXVoiceChangerType.getNativeValue());
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceEarMonitorVolume(int i16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetVoiceEarMonitorVolume(j16, i16);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoicePitch(double d16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeSetVoicePitch(j16, d16);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceReverbType(TXAudioEffectManager.TXVoiceReverbType tXVoiceReverbType) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 == 0 || tXVoiceReverbType == null) {
            return;
        }
        nativeSetVoiceReverbType(j16, tXVoiceReverbType.getNativeValue());
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public boolean startPlayMusic(TXAudioEffectManager.AudioMusicParam audioMusicParam) {
        if (audioMusicParam == null) {
            LiteavLog.e(TAG, "startPlayMusic invalid params");
            return false;
        }
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 == 0) {
            return true;
        }
        nativeStartPlayMusic(j16, audioMusicParam.f27776id, new AudioBgmParams(audioMusicParam));
        return true;
    }

    public void stopAllAudioEffects() {
        if (this.mNativeAudioEffectMgr != 0) {
            synchronized (this) {
                for (Integer num : this.mEffectIdList) {
                    this.mMusicPlayObserver.removeObserver(convertToEffectId(num.intValue()));
                    nativeStopPlayMusic(this.mNativeAudioEffectMgr, convertToEffectId(num.intValue()));
                }
                this.mEffectIdList.clear();
            }
        }
    }

    public void stopAudioEffect(int i16) {
        if (this.mNativeAudioEffectMgr != 0) {
            this.mMusicPlayObserver.removeObserver(convertToEffectId(i16));
            nativeStopPlayMusic(this.mNativeAudioEffectMgr, convertToEffectId(i16));
            synchronized (this) {
                int iIndexOf = this.mEffectIdList.indexOf(Integer.valueOf(i16));
                if (iIndexOf >= 0) {
                    this.mEffectIdList.remove(iIndexOf);
                }
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void stopPlayMusic(int i16) {
        long j16 = this.mNativeAudioEffectMgr;
        if (j16 != 0) {
            nativeStopPlayMusic(j16, i16);
        }
    }
}

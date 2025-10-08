package com.tencent.liteav.audio;

/* loaded from: classes14.dex */
public interface TXAudioEffectManager {

    public static class AudioMusicParam {

        /* renamed from: id, reason: collision with root package name */
        public int f27776id;
        public String path;
        public int loopCount = 0;
        public boolean publish = false;
        public boolean isShortFile = false;
        public long startTimeMS = 0;
        public long endTimeMS = -1;

        public AudioMusicParam(int i16, String str) {
            this.path = str;
            this.f27776id = i16;
        }

        public String toString() {
            return "path=" + this.path + ", id=" + this.f27776id + ", loopCount=" + this.loopCount + ", publish=" + this.publish + ", isShortFile=" + this.isShortFile + ", startTimeMS=" + this.startTimeMS + ", endTimeMS=" + this.endTimeMS;
        }
    }

    /* loaded from: classes3.dex */
    public interface TXMusicPlayObserver {
        void onComplete(int i16, int i17);

        void onPlayProgress(int i16, long j16, long j17);

        void onStart(int i16, int i17);
    }

    public interface TXMusicPreloadObserver {
        void onLoadError(int i16, int i17);

        void onLoadProgress(int i16, int i17);
    }

    public enum TXVoiceChangerType {
        TXLiveVoiceChangerType_0(0),
        TXLiveVoiceChangerType_1(1),
        TXLiveVoiceChangerType_2(2),
        TXLiveVoiceChangerType_3(3),
        TXLiveVoiceChangerType_4(4),
        TXLiveVoiceChangerType_5(5),
        TXLiveVoiceChangerType_6(6),
        TXLiveVoiceChangerType_7(7),
        TXLiveVoiceChangerType_8(8),
        TXLiveVoiceChangerType_9(9),
        TXLiveVoiceChangerType_10(10),
        TXLiveVoiceChangerType_11(11);

        private int nativeValue;

        TXVoiceChangerType(int i16) {
            this.nativeValue = i16;
        }

        public final int getNativeValue() {
            return this.nativeValue;
        }
    }

    public enum TXVoiceReverbType {
        TXLiveVoiceReverbType_0(0),
        TXLiveVoiceReverbType_1(1),
        TXLiveVoiceReverbType_2(2),
        TXLiveVoiceReverbType_3(3),
        TXLiveVoiceReverbType_4(4),
        TXLiveVoiceReverbType_5(5),
        TXLiveVoiceReverbType_6(6),
        TXLiveVoiceReverbType_7(7),
        TXLiveVoiceReverbType_8(8),
        TXLiveVoiceReverbType_9(9),
        TXLiveVoiceReverbType_10(10),
        TXLiveVoiceReverbType_11(11);

        private int nativeValue;

        TXVoiceReverbType(int i16) {
            this.nativeValue = i16;
        }

        public final int getNativeValue() {
            return this.nativeValue;
        }
    }

    void enableVoiceEarMonitor(boolean z16);

    long getMusicCurrentPosInMS(int i16);

    long getMusicDurationInMS(String str);

    int getMusicTrackCount(int i16);

    void pausePlayMusic(int i16);

    boolean preloadMusic(AudioMusicParam audioMusicParam);

    void resumePlayMusic(int i16);

    void seekMusicToPosInMS(int i16, int i17);

    void setAllMusicVolume(int i16);

    void setMusicObserver(int i16, TXMusicPlayObserver tXMusicPlayObserver);

    void setMusicPitch(int i16, float f16);

    void setMusicPlayoutVolume(int i16, int i17);

    void setMusicPublishVolume(int i16, int i17);

    void setMusicScratchSpeedRate(int i16, float f16);

    void setMusicSpeedRate(int i16, float f16);

    void setMusicTrack(int i16, int i17);

    void setPreloadObserver(TXMusicPreloadObserver tXMusicPreloadObserver);

    void setVoiceCaptureVolume(int i16);

    void setVoiceChangerType(TXVoiceChangerType tXVoiceChangerType);

    void setVoiceEarMonitorVolume(int i16);

    void setVoicePitch(double d16);

    void setVoiceReverbType(TXVoiceReverbType tXVoiceReverbType);

    boolean startPlayMusic(AudioMusicParam audioMusicParam);

    void stopPlayMusic(int i16);
}

package org.webrtc;

/* loaded from: classes13.dex */
public class AudioSource extends MediaSource {
    public AudioSource(long j16) {
        super(j16);
    }

    public long getNativeAudioSource() {
        return getNativeMediaSource();
    }
}

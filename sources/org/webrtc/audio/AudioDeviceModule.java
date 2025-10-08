package org.webrtc.audio;

/* loaded from: classes14.dex */
public interface AudioDeviceModule {
    long getNativeAudioDeviceModulePointer();

    void release();

    void setMicrophoneMute(boolean z16);

    void setSpeakerMute(boolean z16);
}

package org.webrtc;

/* loaded from: classes13.dex */
public interface CapturerObserver {
    void onCapturerStarted(boolean z16);

    void onCapturerStopped();

    void onFrameCaptured(VideoFrame videoFrame);
}

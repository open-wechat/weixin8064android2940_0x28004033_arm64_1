package com.tencent.mm.xwebutil;

/* loaded from: classes6.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ XWebAudioPlayerProgress f201513d;

    public v(XWebAudioPlayerProgress xWebAudioPlayerProgress) {
        this.f201513d = xWebAudioPlayerProgress;
    }

    @Override // java.lang.Runnable
    public void run() {
        XWebAudioPlayerProgress xWebAudioPlayerProgress = this.f201513d;
        xWebAudioPlayerProgress.f201435i.setTotalLength(xWebAudioPlayerProgress.f201434h.getWidth());
    }
}

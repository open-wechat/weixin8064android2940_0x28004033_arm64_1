package com.tencent.mm.xwebutil;

/* loaded from: classes6.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ XWebAudioPlayerProgress f201509d;

    public s(XWebAudioPlayerProgress xWebAudioPlayerProgress) {
        this.f201509d = xWebAudioPlayerProgress;
    }

    @Override // java.lang.Runnable
    public void run() {
        XWebAudioPlayerProgress xWebAudioPlayerProgress = this.f201509d;
        xWebAudioPlayerProgress.f201435i.setTotalLength(xWebAudioPlayerProgress.f201434h.getWidth());
    }
}

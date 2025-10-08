package com.tencent.mm.xwebutil;

/* loaded from: classes6.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ XWebAudioPlayerProgress f201515d;

    public w(XWebAudioPlayerProgress xWebAudioPlayerProgress) {
        this.f201515d = xWebAudioPlayerProgress;
    }

    @Override // java.lang.Runnable
    public void run() {
        XWebAudioPlayerProgress xWebAudioPlayerProgress = this.f201515d;
        xWebAudioPlayerProgress.f201435i.setTotalLength(xWebAudioPlayerProgress.f201434h.getWidth());
    }
}

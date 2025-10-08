package com.tencent.mm.rfx.inner;

/* loaded from: classes14.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RfxDisplayLink f181754d;

    public b(RfxDisplayLink rfxDisplayLink) {
        this.f181754d = rfxDisplayLink;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f181754d.mAnimator.cancel();
    }
}

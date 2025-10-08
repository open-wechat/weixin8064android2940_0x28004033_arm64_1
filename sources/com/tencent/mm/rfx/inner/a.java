package com.tencent.mm.rfx.inner;

/* loaded from: classes14.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RfxDisplayLink f181753d;

    public a(RfxDisplayLink rfxDisplayLink) {
        this.f181753d = rfxDisplayLink;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f181753d.mAnimator.start();
    }
}

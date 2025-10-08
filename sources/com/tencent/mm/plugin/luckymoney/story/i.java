package com.tencent.mm.plugin.luckymoney.story;

/* loaded from: classes10.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137193d;

    public i(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137193d = envelopeAppBarLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137193d;
        TouchCoordinatorLayout touchCoordinatorLayout = envelopeAppBarLayout.f137100x;
        if (touchCoordinatorLayout != null) {
            touchCoordinatorLayout.E = true;
        }
        envelopeAppBarLayout.L1.setStartDelay(700L);
        envelopeAppBarLayout.L1.start();
    }
}

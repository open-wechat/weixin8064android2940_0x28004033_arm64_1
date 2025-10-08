package com.tencent.mm.plugin.luckymoney.story;

import android.view.ViewGroup;

/* loaded from: classes10.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137212d;

    public q(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137212d = envelopeAppBarLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137212d;
        ViewGroup.LayoutParams layoutParams = envelopeAppBarLayout.f137092t.getLayoutParams();
        layoutParams.width = envelopeAppBarLayout.f137090s.getWidth();
        layoutParams.height = envelopeAppBarLayout.f137090s.getHeight();
        envelopeAppBarLayout.f137092t.setLayoutParams(layoutParams);
    }
}

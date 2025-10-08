package com.tencent.mm.plugin.luckymoney.story;

import android.graphics.Rect;

/* loaded from: classes10.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137219d;

    public s(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137219d = envelopeAppBarLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        Rect rect = new Rect();
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137219d;
        envelopeAppBarLayout.f137098w.getGlobalVisibleRect(rect);
        envelopeAppBarLayout.f137098w.setTranslationY((envelopeAppBarLayout.f137084l1 - rect.bottom) / 2.0f);
        envelopeAppBarLayout.f137101x0 = true;
        envelopeAppBarLayout.f137098w.getTranslationY();
    }
}

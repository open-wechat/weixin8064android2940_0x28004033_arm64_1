package com.tencent.mm.plugin.luckymoney.story;

/* loaded from: classes10.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137131d;

    public b0(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137131d = envelopeAppBarLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137131d;
        envelopeAppBarLayout.f137095u1.z(-(envelopeAppBarLayout.getTotalScrollRange() - envelopeAppBarLayout.f137091s1));
        envelopeAppBarLayout.f137103y.setAlpha(1.0f);
    }
}

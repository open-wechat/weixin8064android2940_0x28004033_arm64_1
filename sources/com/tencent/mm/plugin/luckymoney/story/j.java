package com.tencent.mm.plugin.luckymoney.story;

/* loaded from: classes10.dex */
public class j implements i13.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137195a;

    public j(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137195a = envelopeAppBarLayout;
    }

    @Override // i13.e
    public void onComplete(boolean z16) {
        if (z16) {
            EnvelopeAppBarLayout envelopeAppBarLayout = this.f137195a;
            envelopeAppBarLayout.S.setVisibility(8);
            envelopeAppBarLayout.U1 = true;
            envelopeAppBarLayout.q();
        }
    }
}

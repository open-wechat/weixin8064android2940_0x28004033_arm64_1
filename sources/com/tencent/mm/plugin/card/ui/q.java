package com.tencent.mm.plugin.card.ui;

/* loaded from: classes13.dex */
public class q implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardDetailUI f89746a;

    public q(CardDetailUI cardDetailUI) {
        this.f89746a = cardDetailUI;
    }

    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "doMark()", null);
        CardDetailUI cardDetailUI = this.f89746a;
        cardDetailUI.f89403t = true;
        cardDetailUI.V6(true);
        cardDetailUI.f89404u = z16;
        if (cardDetailUI.f89393g.w0()) {
            gm1.t0.sa().b(cardDetailUI.f89394h, um1.a0.z(cardDetailUI.f89393g.a()), 1, 2);
        } else {
            gm1.t0.sa().b(cardDetailUI.f89394h, um1.a0.z(cardDetailUI.f89393g.a()), 1, 1);
        }
    }

    public void b(String str) {
        int i16 = CardDetailUI.T;
        CardDetailUI cardDetailUI = this.f89746a;
        cardDetailUI.V6(true);
        rg0.j1.n().f345592b.g(new gm1.m0(cardDetailUI.f89393g.g(), str, 18));
    }
}

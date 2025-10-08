package com.tencent.mm.plugin.card.ui;

import android.content.res.Resources;

/* loaded from: classes13.dex */
public class o implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardDetailUI f89715d;

    public o(CardDetailUI cardDetailUI) {
        this.f89715d = cardDetailUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) throws Resources.NotFoundException {
        if (!z16) {
            return true;
        }
        CardDetailUI cardDetailUI = this.f89715d;
        if (cardDetailUI.N == -85.0f && cardDetailUI.P == -1000.0f) {
            cardDetailUI.N = f17;
            cardDetailUI.P = f16;
            fm1.g0 g0VarPa = gm1.t0.Pa();
            float f18 = cardDetailUI.N;
            float f19 = cardDetailUI.P;
            g0VarPa.f231676d = f18;
            g0VarPa.f231677e = f19;
            g0VarPa.f231678f = System.currentTimeMillis() / 1000;
        }
        fm1.p pVar = cardDetailUI.R;
        float f26 = cardDetailUI.P;
        float f27 = cardDetailUI.N;
        synchronized (pVar.f231720i) {
            pVar.f231723o = f27;
            pVar.f231724p = f26;
        }
        if (cardDetailUI.L) {
            cardDetailUI.K6();
            cardDetailUI.L = false;
        }
        ru0.e eVar = cardDetailUI.M;
        if (eVar != null) {
            ((ru0.p) eVar).k(cardDetailUI.S);
        }
        return false;
    }
}

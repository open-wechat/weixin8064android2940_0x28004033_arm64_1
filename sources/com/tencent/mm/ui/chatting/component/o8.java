package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class o8 implements pj {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n8 f187889a;

    public o8(n8 n8Var) {
        this.f187889a = n8Var;
    }

    public void a(boolean z16) {
        kk kkVar = (kk) ((hx4.c2) this.f187889a.f186947d.f315255c.a(hx4.c2.class));
        kkVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TranslateWhileWriteComponent", "setTranslating() called with: enable = " + z16, null);
        if (z16) {
            if (kkVar.f187687u.length() == 0) {
                kkVar.q0(nj.f187856d);
            }
            kkVar.v0();
        } else {
            kkVar.r0(-1);
            kkVar.s0(true);
        }
        oj ojVar = kkVar.A;
        ojVar.getClass();
        com.tencent.mm.sdk.platformtools.r4.H(ojVar.f187909a.n0()).putInt(ojVar.a("useTrans"), 0);
    }
}

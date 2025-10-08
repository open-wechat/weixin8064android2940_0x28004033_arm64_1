package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class m1 implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g2 f187759a;

    public m1(g2 g2Var) {
        this.f187759a = g2Var;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public void a(int i16, int i17, String str, ns4.c cVar) {
        g2 g2Var = this.f187759a;
        if (com.tencent.mm.sdk.platformtools.x8.U0(g2Var.f186947d.g()) && !g2Var.r0(g2Var.f186947d.g(), i16, i17, str)) {
            tw4.e1.r(g2Var.f186947d.g(), g2Var.f186947d.q().getString(R.string.f48166g24), g2Var.f186947d.q().getString(R.string.f46545yv));
        }
    }
}

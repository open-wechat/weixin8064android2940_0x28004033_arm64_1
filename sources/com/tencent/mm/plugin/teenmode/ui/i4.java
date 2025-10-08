package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class i4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l4 f163127d;

    public i4(l4 l4Var) {
        this.f163127d = l4Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        String str = ((m44.t1) bv4.n0.c(m44.t1.class)).f302564h;
        l4 l4Var = this.f163127d;
        if (str == null) {
            g4Var.f(2, l4Var.f163160d.getString(R.string.jt_));
            return;
        }
        g4Var.f(0, l4Var.f163160d.getString(R.string.jtg));
        if (nt0.b2.X()) {
            return;
        }
        g4Var.f(1, l4Var.f163160d.getString(R.string.f49097jt3));
    }
}

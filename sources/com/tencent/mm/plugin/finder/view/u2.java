package com.tencent.mm.plugin.finder.view;

import android.view.View;

/* loaded from: classes.dex */
public class u2 extends o9.c {

    /* renamed from: a */
    public final /* synthetic */ w2 f125111a;

    public u2(w2 w2Var) {
        this.f125111a = w2Var;
    }

    @Override // o9.c
    public void a(View view, float f16) {
    }

    @Override // o9.c
    public void b(View view, int i16) {
        StringBuilder sb6 = new StringBuilder("onStateChanged ");
        sb6.append(i16);
        sb6.append(", isShowing:");
        w2 w2Var = this.f125111a;
        sb6.append(w2Var.f125214d.isShowing());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderBottomSheet", sb6.toString(), null);
        if (i16 == 4 && w2Var.d() && w2Var.f125214d.isShowing()) {
            w2Var.h();
        }
    }
}

package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.view.View;

/* loaded from: classes6.dex */
public final class p implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f177322d;

    /* renamed from: e */
    public final /* synthetic */ qo4.w1 f177323e;

    /* renamed from: f */
    public final /* synthetic */ Context f177324f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.webview.core.q0 f177325g;

    /* renamed from: h */
    public final /* synthetic */ vk4.m0 f177326h;

    /* renamed from: i */
    public final /* synthetic */ View f177327i;

    public p(com.tencent.mm.ui.widget.dialog.i1 i1Var, qo4.w1 w1Var, Context context, com.tencent.mm.plugin.webview.core.q0 q0Var, vk4.m0 m0Var, View view) {
        this.f177322d = i1Var;
        this.f177323e = w1Var;
        this.f177324f = context;
        this.f177325g = q0Var;
        this.f177326h = m0Var;
        this.f177327i = view;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f177322d;
        kotlin.jvm.internal.o.d(i1Var);
        int i16 = i1Var.J1 ? 3 : 1;
        Context context = this.f177324f;
        kotlin.jvm.internal.o.d(g4Var);
        kotlin.jvm.internal.o.d(i1Var);
        ((com.tencent.mm.pluginsdk.forward.m) this.f177323e).da(context, g4Var, i1Var, i16, new o(this.f177327i, i1Var, this.f177324f));
        this.f177326h.f384070c = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).o(this.f177325g.i());
    }
}

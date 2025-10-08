package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;

/* loaded from: classes6.dex */
public final class ne implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ qo4.w1 f81826d;

    /* renamed from: e */
    public final /* synthetic */ Context f81827e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f81828f;

    /* renamed from: g */
    public final /* synthetic */ f3 f81829g;

    public ne(qo4.w1 w1Var, Context context, com.tencent.mm.ui.widget.dialog.i1 i1Var, f3 f3Var) {
        this.f81826d = w1Var;
        this.f81827e = context;
        this.f81828f = i1Var;
        this.f81829g = f3Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        Context context = this.f81827e;
        kotlin.jvm.internal.o.d(g4Var);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f81828f;
        int i16 = re.f81976b;
        ((com.tencent.mm.pluginsdk.forward.m) this.f81826d).fa(context, g4Var, i1Var, he.f81633a, 3, new me(this.f81829g, i1Var));
    }
}

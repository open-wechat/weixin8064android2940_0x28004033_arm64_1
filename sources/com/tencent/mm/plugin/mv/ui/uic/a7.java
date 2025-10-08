package com.tencent.mm.plugin.mv.ui.uic;

import android.app.Activity;

/* loaded from: classes3.dex */
public final class a7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f142215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f142216e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f142217f;

    public a7(qo4.w1 w1Var, q7 q7Var, kotlin.jvm.internal.h0 h0Var) {
        this.f142215d = w1Var;
        this.f142216e = q7Var;
        this.f142217f = h0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        Activity context = this.f142216e.getContext();
        kotlin.jvm.internal.o.d(g4Var);
        ((com.tencent.mm.pluginsdk.forward.m) this.f142215d).aa(context, g4Var, (com.tencent.mm.ui.widget.dialog.i1) this.f142217f.f292782d);
    }
}

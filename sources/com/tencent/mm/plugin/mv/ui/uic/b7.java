package com.tencent.mm.plugin.mv.ui.uic;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class b7 implements tw4.s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f142244a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f142245b;

    public b7(qo4.w1 w1Var, kotlin.jvm.internal.h0 h0Var) {
        this.f142244a = w1Var;
        this.f142245b = h0Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = (com.tencent.mm.ui.widget.dialog.i1) this.f142245b.f292782d;
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        ((com.tencent.mm.pluginsdk.forward.m) this.f142244a).Ia(i1Var, (tw4.h4) menuItem);
    }
}

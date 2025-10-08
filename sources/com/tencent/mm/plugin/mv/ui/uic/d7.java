package com.tencent.mm.plugin.mv.ui.uic;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class d7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f142284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f142285e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142286f;

    public d7(qo4.w1 w1Var, q7 q7Var, xa3.u uVar) {
        this.f142284d = w1Var;
        this.f142285e = q7Var;
        this.f142286f = uVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        c7 c7Var = new c7(this.f142285e, this.f142286f);
        ((com.tencent.mm.pluginsdk.forward.m) this.f142284d).Fa((tw4.h4) menuItem, c7Var);
    }
}

package com.tencent.mm.plugin.card.ui.v3;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes4.dex */
public final class r1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f89985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f89986f;

    public r1(VipCardListUI vipCardListUI, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2) {
        this.f89984d = vipCardListUI;
        this.f89985e = c0Var;
        this.f89986f = c0Var2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        VipCardListUI vipCardListUI = this.f89984d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) vipCardListUI.getContext(), 1, false);
        i1Var.f198461i = new p1(this.f89985e, vipCardListUI, this.f89986f);
        i1Var.f198469q = new q1(vipCardListUI);
        i1Var.u();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 1);
        return false;
    }
}

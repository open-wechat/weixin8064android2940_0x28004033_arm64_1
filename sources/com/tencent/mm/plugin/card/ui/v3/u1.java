package com.tencent.mm.plugin.card.ui.v3;

import android.content.Context;
import android.view.MenuItem;
import java.util.List;

/* loaded from: classes4.dex */
public final class u1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f90003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f90004e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f90005f;

    public u1(VipCardListUI vipCardListUI, List list, List list2) {
        this.f90003d = vipCardListUI;
        this.f90004e = list;
        this.f90005f = list2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        VipCardListUI vipCardListUI = this.f90003d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) vipCardListUI.getContext(), 1, false);
        i1Var.f198461i = new s1(this.f90004e, vipCardListUI);
        i1Var.f198469q = new t1(vipCardListUI, this.f90005f);
        i1Var.u();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 1);
        return false;
    }
}

package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class cg implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f106228d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.r0 f106229e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f106230f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f106231g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f106232h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f106233i;

    public cg(vf vfVar, c75.r0 r0Var, View view, qb2.fd fdVar, View view2, kotlin.jvm.internal.h0 h0Var) {
        this.f106228d = vfVar;
        this.f106229e = r0Var;
        this.f106230f = view;
        this.f106231g = fdVar;
        this.f106232h = view2;
        this.f106233i = h0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.plugin.finder.view.op opVar = com.tencent.mm.plugin.finder.view.op.f124776a;
        tb2.e eVarS0 = this.f106228d.S0();
        kotlinx.coroutines.x0 x0Var = this.f106229e.f20430d;
        View view = this.f106230f;
        vf vfVar = this.f106228d;
        ViewGroup viewGroup = vfVar.f3734d;
        kotlin.jvm.internal.o.d(menuItem);
        opVar.c(1, eVarS0, x0Var, view, vfVar, viewGroup, menuItem, i16, this.f106231g);
        this.f106232h.setBackground((Drawable) this.f106233i.f292782d);
        com.tencent.mm.plugin.finder.view.nb.f124668a.a();
    }
}

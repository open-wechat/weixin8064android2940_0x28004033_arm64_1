package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class zf implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f109274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.r0 f109275e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f109276f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f109277g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f109278h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109279i;

    public zf(vf vfVar, c75.r0 r0Var, View view, qb2.fd fdVar, View view2, kotlin.jvm.internal.h0 h0Var) {
        this.f109274d = vfVar;
        this.f109275e = r0Var;
        this.f109276f = view;
        this.f109277g = fdVar;
        this.f109278h = view2;
        this.f109279i = h0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.plugin.finder.view.op opVar = com.tencent.mm.plugin.finder.view.op.f124776a;
        tb2.e eVarS0 = this.f109274d.S0();
        kotlinx.coroutines.x0 x0Var = this.f109275e.f20430d;
        View view = this.f109276f;
        vf vfVar = this.f109274d;
        ViewGroup viewGroup = vfVar.f3734d;
        kotlin.jvm.internal.o.d(menuItem);
        opVar.b(1, eVarS0, x0Var, view, vfVar, viewGroup, menuItem, i16, this.f109277g);
        this.f109278h.setBackground((Drawable) this.f109279i.f292782d);
        com.tencent.mm.plugin.finder.view.nb.f124668a.a();
    }
}

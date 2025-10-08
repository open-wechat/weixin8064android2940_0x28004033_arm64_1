package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.view.MenuItem;
import wq4.gx0;
import wq4.xk2;

/* loaded from: classes.dex */
public final class t5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gx0 f122106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFansListUI f122107e;

    public t5(gx0 gx0Var, FinderFansListUI finderFansListUI) {
        this.f122106d = gx0Var;
        this.f122107e = finderFansListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String string;
        if (menuItem.getItemId() != 1001 || (string = this.f122106d.getString(2)) == null) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fk2.f3.Mc((fk2.f3) mVarC, context, 8L, 3L, false, 0, 0, null, 120, null);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        s5 s5Var = new s5(this.f122107e);
        k32.c cVar = k32.c.f285987e;
        cVar.getClass();
        xk2 xk2Var = new xk2();
        xk2Var.set(0, string);
        k32.u0.r(cVar, xk2Var, s5Var, false, false, null, null, 60, null);
    }
}

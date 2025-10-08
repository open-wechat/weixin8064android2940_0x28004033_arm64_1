package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import wq4.ss0;

/* loaded from: classes.dex */
public final class b00 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.j0 f125798d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c00 f125799e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f125800f;

    public b00(sf2.j0 j0Var, c00 c00Var, Context context) {
        this.f125798d = j0Var;
        this.f125799e = c00Var;
        this.f125800f = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        c00 c00Var = this.f125799e;
        Context context = this.f125800f;
        sf2.j0 j0Var = this.f125798d;
        if (itemId == 1) {
            ss0 ss0Var = (ss0) j0Var.f355421d.getCustom(0);
            if (ss0Var != null) {
                long j16 = ss0Var.getLong(0);
                ma5.g gVarJ = new g32.w(j16).j();
                gVarJ.I(c00Var.getActivity());
                ah0.v.S(gVarJ, new zz(context, j16));
                return;
            }
            return;
        }
        if (itemId != 2) {
            return;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        ss0 ss0Var2 = (ss0) j0Var.f355421d.getCustom(0);
        long j17 = ss0Var2 != null ? ss0Var2.getLong(0) : 0L;
        a00 a00Var = new a00(c00Var);
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        i1Var.q(context.getResources().getString(R.string.nrv), 17, 0);
        i1Var.f198461i = new b32.n(1, context);
        i1Var.f198469q = new b32.o(1, a00Var, context);
        i1Var.f198453d = new b32.p(a00Var);
        i1Var.f198483x = new b32.q(1, context, j17);
        i1Var.u();
    }
}

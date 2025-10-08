package com.tencent.mm.plugin.finder.ui.fav;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.t4;

/* loaded from: classes2.dex */
public final class n implements t4 {

    /* renamed from: d */
    public final /* synthetic */ o f121508d;

    /* renamed from: e */
    public final /* synthetic */ View f121509e;

    /* renamed from: f */
    public final /* synthetic */ int f121510f;

    public n(o oVar, View view, int i16) {
        this.f121508d = oVar;
        this.f121509e = view;
        this.f121510f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        oh5.f0 f0Var;
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            o oVar = this.f121508d;
            if (itemId == oVar.f121514m) {
                Context context = this.f121509e.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                i1 i1Var = new i1(context, 1, true);
                i1Var.q(context.getString(R.string.dep), 17, is4.a.b(context, 12));
                i1Var.f198461i = new j(oVar, context);
                i1Var.f198469q = new k(oVar, this.f121510f);
                i1Var.u();
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("FinderGlobalFavPresenter", "[OnMMMenuItemSelectedListener] item = null!!", null);
        }
    }
}

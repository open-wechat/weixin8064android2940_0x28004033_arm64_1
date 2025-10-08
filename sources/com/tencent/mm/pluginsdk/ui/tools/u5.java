package com.tencent.mm.pluginsdk.ui.tools;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class u5 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ w5 f181461d;

    public u5(w5 w5Var) {
        this.f181461d = w5Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.d(menuItem);
        w5 w5Var = this.f181461d;
        w5.a(w5Var, menuItem);
        di5.l lVar = w5Var.f181492i;
        if (lVar != null) {
            lVar.invoke(menuItem);
        }
    }
}

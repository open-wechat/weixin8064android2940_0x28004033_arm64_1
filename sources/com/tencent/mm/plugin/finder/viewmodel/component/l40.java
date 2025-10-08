package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MenuItem;
import android.view.View;

/* loaded from: classes2.dex */
public final class l40 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f126976d;

    public l40(t40 t40Var) {
        this.f126976d = t40Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        t40.B3(this.f126976d);
        View actionView = it.getActionView();
        if (actionView == null) {
            return true;
        }
        j42.o0.e(actionView, "personal_set", 0, 29309, false, true, null, null, 106, null);
        return true;
    }
}

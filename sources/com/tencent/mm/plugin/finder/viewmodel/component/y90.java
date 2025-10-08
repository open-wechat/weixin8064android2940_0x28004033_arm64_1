package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class y90 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ba0 f128382d;

    public y90(ba0 ba0Var) {
        this.f128382d = ba0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f128382d.getActivity().finish();
        return true;
    }
}

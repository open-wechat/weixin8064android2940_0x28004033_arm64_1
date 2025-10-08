package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class m70 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ n70 f127090d;

    public m70(n70 n70Var) {
        this.f127090d = n70Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f127090d.onBackPressed();
        return true;
    }
}

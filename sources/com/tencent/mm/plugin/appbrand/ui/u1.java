package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class u1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f85011d;

    public u1(AppBrandDebugUI appBrandDebugUI) {
        this.f85011d = appBrandDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        AppBrandDebugUI appBrandDebugUI = this.f85011d;
        tw4.e1.M(appBrandDebugUI, appBrandDebugUI.getString(R.string.a0e), "", "", Integer.MAX_VALUE, new t1(this.f85011d));
        return true;
    }
}

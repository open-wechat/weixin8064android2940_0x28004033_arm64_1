package com.tencent.mm.plugin.webview.modeltools;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class y0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f173313d;

    public y0(z0 z0Var) {
        this.f173313d = z0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        z0 z0Var = this.f173313d;
        z0Var.getClass();
        m2.j("MicroMsg.WebViewPublishImageEntryHelper", "onPublishImageClick", null);
        gj4.m mVar = z0Var.f173322a.f173806x0;
        if (mVar == null) {
            return true;
        }
        mVar.g0("onPublishImageEntryClick", null, null);
        return true;
    }
}

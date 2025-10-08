package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class u implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.core.q0 f177398d;

    public u(com.tencent.mm.plugin.webview.core.q0 q0Var) {
        this.f177398d = q0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        gj4.m mVarG0;
        int itemId = menuItem.getItemId();
        com.tencent.mm.plugin.webview.core.q0 q0Var = this.f177398d;
        if (itemId != 1) {
            if (itemId == 2 && (mVarG0 = q0Var.g0()) != null) {
                mVarG0.i(com.tencent.mm.plugin.appbrand.jsapi.share.d1.NAME, true);
                mVarG0.j0(0, null, 0);
                return;
            }
            return;
        }
        gj4.m mVarG02 = q0Var.g0();
        if (mVarG02 != null) {
            mVarG02.i("sendAppMessage", true);
            mVarG02.h0(null, 0);
        }
    }
}

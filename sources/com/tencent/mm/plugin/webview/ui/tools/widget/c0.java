package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.content.Context;
import android.view.MenuItem;
import android.widget.Toast;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class c0 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ d0 f176974d;

    public c0(d0 d0Var) {
        this.f176974d = d0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        d0 d0Var = this.f176974d;
        Context contextD = d0Var.d();
        Activity activity = contextD instanceof Activity ? (Activity) contextD : null;
        if (activity != null && activity.isFinishing()) {
            return;
        }
        if (menuItem.getItemId() == 1) {
            d0Var.f176988d.f384069b = 2;
        } else {
            d0Var.f176988d.f384069b = 4;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenWebViewMenuHelper", "onMMMenuItemSelected %d", Integer.valueOf(menuItem.getItemId()));
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            gj4.m mVarG0 = d0Var.e().g0();
            if (mVarG0 != null) {
                mVarG0.i("sendAppMessage", true);
                mVarG0.h0(null, 0);
                return;
            }
            return;
        }
        if (itemId == 2) {
            gj4.m mVarG02 = d0Var.e().g0();
            if (mVarG02 != null) {
                mVarG02.i(com.tencent.mm.plugin.appbrand.jsapi.share.d1.NAME, true);
                mVarG02.j0(0, null, 0);
                return;
            }
            return;
        }
        if (itemId != 6) {
            tw4.t4 t4Var = d0Var.f176994j;
            if (t4Var != null) {
                t4Var.onMMMenuItemSelected(menuItem, i16);
                return;
            }
            return;
        }
        String strL0 = d0Var.e().l0();
        if (strL0 == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.b0.e(strL0);
        Toast.makeText(d0Var.d(), d0Var.d().getString(R.string.laa), 0).show();
    }
}

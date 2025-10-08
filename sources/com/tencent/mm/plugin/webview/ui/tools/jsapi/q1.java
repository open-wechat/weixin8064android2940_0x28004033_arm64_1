package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes.dex */
public class q1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175221e;

    public q1(y0 y0Var, gj4.y2 y2Var) {
        this.f175221e = y0Var;
        this.f175220d = y2Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        gj4.y2 y2Var = this.f175220d;
        y0 y0Var = this.f175221e;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            y0Var.l5(y0.D1, 0);
            y0Var.x5(y2Var);
            return;
        }
        y0Var.l5(y0.E1, 0);
        Context context = y0Var.f175432d;
        if (context == null) {
            y0Var.j5(y2Var, "chooseIdCard:fail", null);
            return;
        }
        if (y0Var.D.b("identity_pay_auth", context, new s1(y0Var, y2Var))) {
            return;
        }
        y0Var.j5(y2Var, "chooseIdCard:fail", null);
    }
}

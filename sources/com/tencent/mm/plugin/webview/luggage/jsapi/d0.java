package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes.dex */
public class d0 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ String f172261d;

    /* renamed from: e */
    public final /* synthetic */ Intent f172262e;

    /* renamed from: f */
    public final /* synthetic */ g0 f172263f;

    public d0(g0 g0Var, String str, Intent intent) {
        this.f172263f = g0Var;
        this.f172261d = str;
        this.f172262e = intent;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        Intent intent = this.f172262e;
        g0 g0Var = this.f172263f;
        if (itemId == 1) {
            g0Var.g(this.f172261d, intent);
        } else {
            if (itemId != 2) {
                return;
            }
            g0Var.f(intent);
        }
    }
}

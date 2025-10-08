package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class x6 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ a6 f177469d;

    public x6(a6 a6Var) {
        this.f177469d = a6Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        a6 a6Var = this.f177469d;
        if (itemId == 1) {
            com.tencent.mm.plugin.webview.model.o5.a(a6Var.c().t7(), 1, 1, a6Var.b().getStringExtra("KPublisherId"), a6Var.b().getStringExtra("KAppId"), a6Var.b().getStringExtra("srcUsername"));
            a6Var.c().t8(1);
        } else {
            if (itemId != 2) {
                return;
            }
            com.tencent.mm.plugin.webview.model.o5.a(a6Var.c().t7(), 2, 1, a6Var.b().getStringExtra("KPublisherId"), a6Var.b().getStringExtra("KAppId"), a6Var.b().getStringExtra("srcUsername"));
            a6Var.c0(a6Var.f173846l.containsKey(a6Var.c().f173760g.getUrl()) ? ((Integer) a6Var.f173846l.get(a6Var.c().f173760g.getUrl())).intValue() : 0, 1);
        }
    }
}

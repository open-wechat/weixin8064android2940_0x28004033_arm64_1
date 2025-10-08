package com.tencent.mm.plugin.webview.luggage;

import android.view.MenuItem;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import tw4.t4;

/* loaded from: classes6.dex */
public class o3 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w3 f172557e;

    public o3(w3 w3Var, String str) {
        this.f172557e = w3Var;
        this.f172556d = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        String str = this.f172556d;
        w3 w3Var = this.f172557e;
        if (itemId == 1) {
            z8.h(w3Var.f172637j.f443406d, str, com.tencent.xweb.d.g().a(str), eo.i.b(), new c3(w3Var));
        } else if (itemId == 2) {
            z8.m(w3Var.f172637j.f443406d, str, "", com.tencent.xweb.d.g().a(str), eo.i.b(), null);
        } else {
            if (itemId != 3) {
                return;
            }
            z8.h(w3Var.f172637j.f443406d, str, com.tencent.xweb.d.g().a(str), eo.i.b(), new f3(w3Var));
        }
    }
}

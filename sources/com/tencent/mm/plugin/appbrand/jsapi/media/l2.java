package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes8.dex */
public class l2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f77074d;

    public l2(n2 n2Var) {
        this.f77074d = n2Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        n2 n2Var = this.f77074d;
        if (itemId == 1) {
            n2Var.f77097h.f76904h.f76798g = false;
        } else if (itemId == 2) {
            n2Var.f77097h.f76904h.f76797f = false;
        }
        if (menuItem.getItemId() == 1 && !n2Var.f77097h.D(n2Var.f77093d, n2Var.f77094e, n2Var.f77095f)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiChooseImage", "check camera permission fail", null);
            return;
        }
        if (menuItem.getItemId() == 2 && !n2Var.f77097h.E(n2Var.f77093d, n2Var.f77094e, n2Var.f77095f)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiChooseImage", "check external storage permission fail", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "start select after source choose", null);
        Context context = n2Var.f77096g;
        c3 c3Var = n2Var.f77097h;
        com.tencent.mm.plugin.appbrand.ipc.d.b(context, c3Var.f76904h, c3Var.f76905i);
    }
}

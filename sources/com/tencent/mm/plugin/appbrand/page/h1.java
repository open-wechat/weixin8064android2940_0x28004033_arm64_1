package com.tencent.mm.plugin.appbrand.page;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI;

/* loaded from: classes6.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f81597d;

    public h1(n1 n1Var, com.tencent.luggage.sdk.jsapi.component.b bVar) {
        this.f81597d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.luggage.sdk.jsapi.component.b bVar = this.f81597d;
        String str = bVar.T1().a0().f28810x;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        Intent intentPutExtra = new Intent(bVar.getF139119d(), (Class<?>) AppBrandAuthorizeUI.class).putExtra("key_username", str);
        intentPutExtra.putExtra("key_app_authorize_profile", true);
        oq4.l.j(bVar.getF139119d(), "appbrand", ".ui.AppBrandAuthorizeUI", intentPutExtra, null);
        com.tencent.mm.plugin.appbrand.report.s0.e(bVar.getAppId(), bVar.e1(), 34, "", com.tencent.mm.sdk.platformtools.x8.i1(), 1, 0);
    }
}

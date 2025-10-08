package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class t implements v9 {

    /* renamed from: d */
    public final /* synthetic */ Activity f77796d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77797e;

    /* renamed from: f */
    public final /* synthetic */ int f77798f;

    /* renamed from: g */
    public final /* synthetic */ v f77799g;

    public t(v vVar, Activity activity, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77799g = vVar;
        this.f77796d = activity;
        this.f77797e = c0Var;
        this.f77798f = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWCPayOverseaPrepayRequest", "mmOnActivityResult, resultCode = " + i17, null);
        v vVar = this.f77799g;
        int i18 = this.f77798f;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f77797e;
        if (i17 != -1) {
            c0Var.a(i18, vVar.o("cancel"));
            return;
        }
        if (intent != null && intent.hasExtra("url")) {
            Intent intent2 = new Intent();
            if (intent.hasExtra("view_port_code")) {
                intent2.putExtra("view_port_code", intent.getStringExtra("view_port_code"));
            }
            try {
                intent2.putExtra("rawUrl", intent.getStringExtra("url"));
                oq4.l.j(this.f77796d, "webview", ".ui.tools.WebViewUI", intent2, null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetWCPayOverseaPrepayRequest", "loadUrl ex: %s", e16.getMessage());
            }
        }
        c0Var.a(i18, vVar.o("ok"));
    }
}

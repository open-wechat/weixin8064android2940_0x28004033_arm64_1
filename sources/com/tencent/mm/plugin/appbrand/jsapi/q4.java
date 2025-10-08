package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import java.util.HashMap;

/* loaded from: classes.dex */
public class q4 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f77964a;

    /* renamed from: b */
    public final /* synthetic */ int f77965b;

    /* renamed from: c */
    public final /* synthetic */ r4 f77966c;

    public q4(r4 r4Var, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16) {
        this.f77966c = r4Var;
        this.f77964a = t8Var;
        this.f77965b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        r4 r4Var = this.f77966c;
        int i18 = r4Var.f77978g;
        int i19 = this.f77965b;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f77964a;
        if (i18 != i16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseInvoice", "onActivityResult mismatch requestCode, with appId:%s, callbackId:%d", t8Var.getAppId(), Integer.valueOf(i19));
            t8Var.a(i19, r4Var.o("fail:internal error"));
            return false;
        }
        HashMap map = new HashMap();
        if (i17 != -1) {
            if (i17 == 0) {
                t8Var.a(i19, r4Var.o("cancel"));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseInvoice", "callback cancel", null);
                return true;
            }
            t8Var.a(i19, r4Var.o("fail"));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseInvoice", "callback fail", null);
            return true;
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra("choose_invoice_info");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "";
            }
            map.put("invoiceInfo", stringExtra);
        }
        t8Var.a(i19, r4Var.r("ok", map));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseInvoice", "callback ok values = " + map, null);
        return true;
    }
}

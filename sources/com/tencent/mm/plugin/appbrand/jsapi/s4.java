package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import java.util.HashMap;

/* loaded from: classes.dex */
public class s4 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f78004a;

    /* renamed from: b */
    public final /* synthetic */ int f78005b;

    /* renamed from: c */
    public final /* synthetic */ t4 f78006c;

    public s4(t4 t4Var, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16) {
        this.f78006c = t4Var;
        this.f78004a = t8Var;
        this.f78005b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        t4 t4Var = this.f78006c;
        if (i16 != (t4Var.hashCode() & 65535)) {
            return false;
        }
        int i18 = this.f78005b;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f78004a;
        if (i17 != -1 || intent == null) {
            if (i17 == 0) {
                t8Var.a(i18, t4Var.o("cancel"));
                return true;
            }
            t8Var.a(i18, t4Var.o("fail"));
            return true;
        }
        HashMap map = new HashMap();
        String stringExtra = intent.getStringExtra("choose_invoice_title_info");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseInvoiceTitle", "choose_invoice_title_info is : ".concat(stringExtra), null);
        map.put("invoiceTitleInfo", stringExtra);
        t8Var.a(i18, t4Var.r("ok", map));
        return true;
    }
}

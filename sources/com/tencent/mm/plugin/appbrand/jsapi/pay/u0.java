package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;

/* loaded from: classes.dex */
public class u0 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77805a;

    /* renamed from: b */
    public final /* synthetic */ int f77806b;

    /* renamed from: c */
    public final /* synthetic */ v0 f77807c;

    public u0(v0 v0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77807c = v0Var;
        this.f77805a = c0Var;
        this.f77806b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.JsApiRequestBizSplitBillPayment", "mmOnActivityResult, resultCode = " + i17, null);
        v0 v0Var = this.f77807c;
        int i18 = this.f77806b;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f77805a;
        if (i17 != -1) {
            c0Var.a(i18, v0Var.o("fail"));
            return false;
        }
        if (intent == null || !intent.getBooleanExtra("cancel", false)) {
            c0Var.a(i18, v0Var.o("ok"));
            return true;
        }
        c0Var.a(i18, v0Var.o("cancel"));
        return true;
    }
}

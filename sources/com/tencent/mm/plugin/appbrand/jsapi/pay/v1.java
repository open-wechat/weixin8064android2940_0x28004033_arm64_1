package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import java.io.Serializable;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class v1 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ w1 f77809a;

    /* renamed from: b */
    public final /* synthetic */ WeakReference f77810b;

    /* renamed from: c */
    public final /* synthetic */ int f77811c;

    public v1(w1 w1Var, WeakReference weakReference, int i16) {
        this.f77809a = w1Var;
        this.f77810b = weakReference;
        this.f77811c = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        Serializable serializableExtra;
        String stringExtra;
        String strConcat;
        w1 w1Var = this.f77809a;
        if (w1Var.f77818g != i16) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f77810b.get();
        if (c0Var == null) {
            return true;
        }
        if (intent == null || (serializableExtra = intent.getSerializableExtra("key_result_pay_result")) == null) {
            serializableExtra = com.tencent.mm.ui.u2.FAIL;
        }
        com.tencent.mm.ui.u2 u2Var = (com.tencent.mm.ui.u2) serializableExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("key_result_error_msg")) == null) {
            stringExtra = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("JsApiRequestPersonalPay", "[onResult] result=" + u2Var + ", errorMsg" + stringExtra, null);
        int iOrdinal = u2Var.ordinal();
        if (iOrdinal == 0) {
            strConcat = "ok";
        } else if (iOrdinal == 1) {
            strConcat = stringExtra.length() == 0 ? "fail" : "fail:".concat(stringExtra);
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            strConcat = "cancel";
        }
        c0Var.a(this.f77811c, w1Var.o(strConcat));
        return true;
    }
}

package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import java.io.Serializable;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class c1 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ d1 f77715a;

    /* renamed from: b */
    public final /* synthetic */ WeakReference f77716b;

    /* renamed from: c */
    public final /* synthetic */ int f77717c;

    public c1(d1 d1Var, WeakReference weakReference, int i16) {
        this.f77715a = d1Var;
        this.f77716b = weakReference;
        this.f77717c = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        Serializable serializableExtra;
        String stringExtra;
        String strConcat;
        d1 d1Var = this.f77715a;
        if (d1Var.f77722g != i16) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f77716b.get();
        if (c0Var == null) {
            return true;
        }
        if (intent == null || (serializableExtra = intent.getSerializableExtra("key_result_pay_result")) == null) {
            serializableExtra = com.tencent.mm.ui.q2.FAIL;
        }
        com.tencent.mm.ui.q2 q2Var = (com.tencent.mm.ui.q2) serializableExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("key_result_error_msg")) == null) {
            stringExtra = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("JsApiRequestFaceToFacePayment", "[onResult] result=" + q2Var + ", errorMsg" + stringExtra, null);
        int iOrdinal = q2Var.ordinal();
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
        c0Var.a(this.f77717c, d1Var.o(strConcat));
        return true;
    }
}

package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;

/* loaded from: classes6.dex */
public class k0 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ l0 f76555a;

    public k0(l0 l0Var) {
        this.f76555a = l0Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        l0 l0Var = this.f76555a;
        int i18 = l0Var.f76567f;
        if (i16 != i18) {
            return false;
        }
        if (i18 != i16) {
            return true;
        }
        if (i17 == -1) {
            l0Var.c(i17, intent);
            return true;
        }
        if (intent == null || !intent.hasExtra("result_error_msg")) {
            l0Var.b(-1, "fail:system error {{unknow error}}");
            return true;
        }
        l0Var.b(intent.getIntExtra("result_error_code", -1), intent.getStringExtra("result_error_msg"));
        return true;
    }
}

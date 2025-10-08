package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class c2 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ t8 f77718d;

    /* renamed from: e */
    public final /* synthetic */ int f77719e;

    /* renamed from: f */
    public final /* synthetic */ e2 f77720f;

    public c2(e2 e2Var, t8 t8Var, int i16) {
        this.f77720f = e2Var;
        this.f77718d = t8Var;
        this.f77719e = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        e2 e2Var = this.f77720f;
        if (i16 != (e2Var.hashCode() & 65535)) {
            return;
        }
        e2Var.f77727g = false;
        int intExtra = intent != null ? intent.getIntExtra("key_err_code", 1) : 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestVirtualPayment", "resultCode:%d,result:%d", Integer.valueOf(i17), Integer.valueOf(intExtra));
        int i18 = this.f77719e;
        t8 t8Var = this.f77718d;
        if (i17 != -1) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(intExtra));
            t8Var.a(i18, e2Var.r("cancel", map));
        } else {
            if (intExtra == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestVirtualPayment", "requestIAP ok", null);
                t8Var.a(i18, e2Var.o("ok"));
                return;
            }
            HashMap map2 = new HashMap();
            String stringExtra = intent.getStringExtra("key_err_msg");
            boolean z16 = x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "";
            }
            map2.put("errCode", Integer.valueOf(intExtra));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestVirtualPayment", "requestVirtualPayment errCode: %d, errMsg: %s", Integer.valueOf(intExtra), stringExtra);
            t8Var.a(i18, e2Var.r("fail ".concat(stringExtra), map2));
        }
    }
}

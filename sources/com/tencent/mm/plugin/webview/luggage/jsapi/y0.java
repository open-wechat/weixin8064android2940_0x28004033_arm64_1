package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class y0 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ zc.b f172486d;

    /* renamed from: e */
    public final /* synthetic */ z0 f172487e;

    public y0(z0 z0Var, zc.b bVar) {
        this.f172487e = z0Var;
        this.f172486d = bVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 != (this.f172487e.hashCode() & 65535)) {
            return;
        }
        zc.b bVar = this.f172486d;
        if (i17 == -1) {
            bVar.a();
            return;
        }
        if (i17 != 5) {
            bVar.c("cancel", null);
            return;
        }
        HashMap map = new HashMap();
        int intExtra = intent.getIntExtra("key_jsapi_pay_err_code", 0);
        String stringExtra = intent.getStringExtra("key_jsapi_pay_err_msg");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        map.put("err_code", Integer.valueOf(intExtra));
        map.put("err_desc", stringExtra);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetBrandWCPayRequest", "errCode: %d, errMsg: %s", Integer.valueOf(intExtra), stringExtra);
        bVar.b("fail", map);
    }
}

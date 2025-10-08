package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class j2 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j2 f176138d = new j2();

    /* JADX WARN: Removed duplicated region for block: B:114:0x02d5 A[Catch: all -> 0x02e8, TryCatch #5 {all -> 0x02e8, blocks: (B:112:0x02cf, B:114:0x02d5, B:117:0x02e1), top: B:164:0x02cf }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e1 A[Catch: all -> 0x02e8, TRY_LEAVE, TryCatch #5 {all -> 0x02e8, blocks: (B:112:0x02cf, B:114:0x02d5, B:117:0x02e1), top: B:164:0x02cf }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02fa A[Catch: all -> 0x0303, TryCatch #1 {all -> 0x0303, blocks: (B:123:0x02f4, B:125:0x02fa, B:127:0x0300), top: B:156:0x02f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03cf  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // gj4.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(gj4.j r23, gj4.y2 r24) {
        /*
            Method dump skipped, instructions count: 1104
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.j2.a(gj4.j, gj4.y2):boolean");
    }

    @Override // gj4.q2
    public int b() {
        return 485;
    }

    @Override // gj4.q2
    public String c() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.x1.NAME;
    }

    public final void e(gj4.j env, gj4.y2 msg, int i16, int i17, Intent intent) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestScanPOSPay", "mmActivityResult requestCode: %d, resultCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (!com.tencent.mm.sdk.platformtools.x8.D0(com.tencent.mm.plugin.appbrand.jsapi.pay.x1.NAME, msg.f247564i)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestScanPOSPay", "request pay, wrong function", null);
            return;
        }
        gj4.g gVar = env.f247399d;
        if (i17 == -1) {
            HashMap map = new HashMap();
            com.tencent.mm.plugin.webview.model.v3 v3Var = com.tencent.mm.plugin.webview.model.c4.f172774g;
            if (intent == null) {
                v3Var.a(vk4.a0.f383975m);
                gVar.c(msg.f247558c, msg.f247564i + ":ok", map);
                return;
            }
            int intExtra = intent.getIntExtra("key_is_clear_failure", -1);
            if (intExtra == 0) {
                map.put("pay_status", "pending");
            } else if (intExtra == 1) {
                map.put("pay_status", "fail");
            }
            v3Var.a(vk4.a0.f383975m);
            gVar.c(msg.f247558c, msg.f247564i + ":ok", map);
            int intExtra2 = intent.getIntExtra("key_jsapi_close_page_after_pay", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestScanPOSPay", "closePage: %s", Integer.valueOf(intExtra2));
            if (intExtra2 == 1) {
                try {
                    com.tencent.mm.plugin.webview.stub.z0 z0VarB = env.b();
                    if (z0VarB != null) {
                        z0VarB.Ta();
                    }
                    com.tencent.mm.plugin.webview.stub.z0 z0VarB2 = env.b();
                    if (z0VarB2 != null) {
                        z0VarB2.b(null);
                        return;
                    }
                    return;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiRequestScanPOSPay", e16, "", new Object[0]);
                    return;
                }
            }
            return;
        }
        if (i17 != 5) {
            HashMap map2 = new HashMap();
            if (intent != null) {
                int intExtra3 = intent.getIntExtra("key_is_clear_failure", -1);
                if (intExtra3 == 0) {
                    map2.put("pay_status", "pending");
                } else if (intExtra3 == 1) {
                    map2.put("pay_status", "fail");
                }
                String stringExtra = intent.getStringExtra("key_pay_fail_reason");
                if (stringExtra != null) {
                    String str = stringExtra.length() > 0 ? stringExtra : null;
                    if (str != null) {
                        map2.put("fail_reason", str);
                    }
                }
            }
            gVar.c(msg.f247558c, msg.f247564i + ":cancel", map2);
            return;
        }
        HashMap map3 = new HashMap();
        if (intent != null) {
            int intExtra4 = intent.getIntExtra("key_jsapi_pay_err_code", 0);
            String stringExtra2 = intent.getStringExtra("key_jsapi_pay_err_msg");
            String str2 = stringExtra2 != null ? stringExtra2 : "";
            map3.put("err_code", Integer.valueOf(intExtra4));
            map3.put("err_desc", str2);
            String stringExtra3 = intent.getStringExtra("key_pay_fail_reason");
            if (stringExtra3 != null) {
                String str3 = stringExtra3.length() > 0 ? stringExtra3 : null;
                if (str3 != null) {
                    map3.put("fail_reason", str3);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestScanPOSPay", "hy: pay jsapi failed. errCode: %d, errMsg: %s", Integer.valueOf(intExtra4), str2);
        }
        gVar.c(msg.f247558c, msg.f247564i + ":fail", map3);
    }
}

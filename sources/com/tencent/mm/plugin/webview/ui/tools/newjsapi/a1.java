package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;
import com.tencent.mm.autogen.events.JSAPIPayEndResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.sh;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class a1 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a1 f175862d = new a1();

    /* renamed from: e, reason: collision with root package name */
    public static gj4.j f175863e;

    /* renamed from: f, reason: collision with root package name */
    public static gj4.y2 f175864f;

    /* renamed from: g, reason: collision with root package name */
    public static final IListener f175865g;

    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f175865g = new IListener<JSAPIPayEndResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.newjsapi.JsApiGetBrandWCPayRequest$jsapiPayEndResultListener$1
            {
                this.__eventId = 963039593;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                gj4.y2 y2Var;
                JSAPIPayEndResultEvent event = (JSAPIPayEndResultEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetBrandWCPayRequest", "receive JSAPIPayEndResultEvent callback", null);
                sh shVar = event.f51789g;
                int i16 = shVar.f214095c;
                if (i16 != 214) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetBrandWCPayRequest", "reqestcode is " + i16 + ",not REQUEST_CODE_GET_BRAND_WCPAY_REQUEST, ignore", null);
                    return false;
                }
                gj4.j jVar = a1.f175863e;
                if (jVar == null || (y2Var = a1.f175864f) == null) {
                    return false;
                }
                a1.f175862d.e(jVar, y2Var, i16, shVar.f214094b, shVar.f214093a);
                return false;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0227 A[Catch: all -> 0x023a, TryCatch #6 {all -> 0x023a, blocks: (B:98:0x0221, B:100:0x0227, B:103:0x0233), top: B:151:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0233 A[Catch: all -> 0x023a, TRY_LEAVE, TryCatch #6 {all -> 0x023a, blocks: (B:98:0x0221, B:100:0x0227, B:103:0x0233), top: B:151:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024c A[Catch: all -> 0x0255, TryCatch #3 {all -> 0x0255, blocks: (B:109:0x0246, B:111:0x024c, B:113:0x0252), top: B:145:0x0246 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a5 A[Catch: all -> 0x0188, TryCatch #5 {all -> 0x0188, blocks: (B:51:0x013e, B:53:0x0174, B:73:0x01ce, B:75:0x01d3, B:70:0x01a5, B:71:0x01b9, B:77:0x01e8, B:79:0x01ec, B:80:0x01ee, B:82:0x01f2, B:83:0x01f4, B:85:0x01f8, B:86:0x01fa, B:88:0x0202, B:89:0x0204, B:91:0x020c, B:92:0x020e), top: B:149:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b9 A[Catch: all -> 0x0188, TryCatch #5 {all -> 0x0188, blocks: (B:51:0x013e, B:53:0x0174, B:73:0x01ce, B:75:0x01d3, B:70:0x01a5, B:71:0x01b9, B:77:0x01e8, B:79:0x01ec, B:80:0x01ee, B:82:0x01f2, B:83:0x01f4, B:85:0x01f8, B:86:0x01fa, B:88:0x0202, B:89:0x0204, B:91:0x020c, B:92:0x020e), top: B:149:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ce A[Catch: all -> 0x0188, TryCatch #5 {all -> 0x0188, blocks: (B:51:0x013e, B:53:0x0174, B:73:0x01ce, B:75:0x01d3, B:70:0x01a5, B:71:0x01b9, B:77:0x01e8, B:79:0x01ec, B:80:0x01ee, B:82:0x01f2, B:83:0x01f4, B:85:0x01f8, B:86:0x01fa, B:88:0x0202, B:89:0x0204, B:91:0x020c, B:92:0x020e), top: B:149:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e7  */
    @Override // gj4.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(gj4.j r18, gj4.y2 r19) {
        /*
            Method dump skipped, instructions count: 982
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.a1.a(gj4.j, gj4.y2):boolean");
    }

    @Override // gj4.q2
    public int b() {
        return 28;
    }

    @Override // gj4.q2
    public String c() {
        return "getBrandWCPayRequest";
    }

    public final void e(gj4.j env, gj4.y2 msg, int i16, int i17, Intent intent) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetBrandWCPayRequest", "mmActivityResult requestCode: %d, resultCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (!com.tencent.mm.sdk.platformtools.x8.D0("getBrandWCPayRequest", msg.f247564i)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetBrandWCPayRequest", "request pay, wrong function", null);
            return;
        }
        gj4.g gVar = env.f247399d;
        if (i17 == -1) {
            HashMap map = new HashMap();
            com.tencent.mm.plugin.webview.model.v3 v3Var = com.tencent.mm.plugin.webview.model.c4.f172774g;
            if (intent != null) {
                int intExtra = intent.getIntExtra("key_is_clear_failure", -1);
                if (intExtra == 0) {
                    map.put("pay_status", "pending");
                } else if (intExtra == 1) {
                    map.put("pay_status", "fail");
                }
                v3Var.a(vk4.a0.f383975m);
                gVar.c(msg.f247558c, "get_brand_wcpay_request:ok", map);
                int intExtra2 = intent.getIntExtra("key_jsapi_close_page_after_pay", 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetBrandWCPayRequest", "closePage: %s", Integer.valueOf(intExtra2));
                if (intExtra2 == 1) {
                    try {
                        com.tencent.mm.plugin.webview.stub.z0 z0VarB = env.b();
                        if (z0VarB != null) {
                            z0VarB.Ta();
                        }
                        com.tencent.mm.plugin.webview.stub.z0 z0VarB2 = env.b();
                        if (z0VarB2 != null) {
                            z0VarB2.b(null);
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiGetBrandWCPayRequest", e16, "", new Object[0]);
                    }
                }
            } else {
                v3Var.a(vk4.a0.f383975m);
                gVar.c(msg.f247558c, "get_brand_wcpay_request:ok", map);
            }
        } else if (i17 != 5) {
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
                    if (!(stringExtra.length() > 0)) {
                        stringExtra = null;
                    }
                    if (stringExtra != null) {
                        map2.put("fail_reason", stringExtra);
                    }
                }
            }
            gVar.c(msg.f247558c, "get_brand_wcpay_request:cancel", map2);
        } else {
            HashMap map3 = new HashMap();
            if (intent != null) {
                int intExtra4 = intent.getIntExtra("key_jsapi_pay_err_code", 0);
                String stringExtra2 = intent.getStringExtra("key_jsapi_pay_err_msg");
                String str = stringExtra2 != null ? stringExtra2 : "";
                map3.put("err_code", Integer.valueOf(intExtra4));
                map3.put("err_desc", str);
                String stringExtra3 = intent.getStringExtra("key_pay_fail_reason");
                if (stringExtra3 != null) {
                    if (!(stringExtra3.length() > 0)) {
                        stringExtra3 = null;
                    }
                    if (stringExtra3 != null) {
                        map3.put("fail_reason", stringExtra3);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetBrandWCPayRequest", "hy: pay jsapi failed. errCode: %d, errMsg: %s", Integer.valueOf(intExtra4), str);
            }
            gVar.c(msg.f247558c, "get_brand_wcpay_request:fail", map3);
        }
        f175865g.dead();
        f175863e = null;
        f175864f = null;
    }
}

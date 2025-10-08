package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.utils.y4;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public enum AppBrandJsApiPayService {
    INSTANCE;

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$1 */
    public class AnonymousClass1 implements di5.l {

        /* renamed from: d */
        public final /* synthetic */ WalletJsapiData f77628d;

        /* renamed from: e */
        public final /* synthetic */ int f77629e;

        /* renamed from: f */
        public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77630f;

        /* renamed from: g */
        public final /* synthetic */ h f77631g;

        /* renamed from: h */
        public final /* synthetic */ C1WxPayResultDispatcher f77632h;

        /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$1$1 */
        class C00561 implements v9 {
            public C00561() {
            }

            @Override // com.tencent.mm.ui.qc
            public void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                if (i == i16) {
                    c1WxPayResultDispatcher.a(i17, intent, PayResultCallbackReason.ActivityResult);
                    return;
                }
                Object[] objArr = new Object[2];
                objArr[0] = c0Var.getAppId();
                h hVar = hVar;
                objArr[1] = Integer.valueOf(hVar != null ? hVar.hashCode() : 0);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandJsApiPayService", "startPay mismatch requestCode, appId:%s, listener.hash[%d]", objArr);
            }
        }

        public AnonymousClass1(AppBrandJsApiPayService appBrandJsApiPayService, WalletJsapiData walletJsapiData, int i16, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, h hVar, C1WxPayResultDispatcher c1WxPayResultDispatcher) {
            walletJsapiData = walletJsapiData;
            i = i16;
            c0Var = c0Var;
            hVar = hVar;
            c1WxPayResultDispatcher = c1WxPayResultDispatcher;
        }

        @Override // di5.l
        public Object invoke(Object obj) {
            ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
            C00561 c00561 = new v9() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.1.1
                public C00561() {
                }

                @Override // com.tencent.mm.ui.qc
                public void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    if (i == i16) {
                        c1WxPayResultDispatcher.a(i17, intent, PayResultCallbackReason.ActivityResult);
                        return;
                    }
                    Object[] objArr = new Object[2];
                    objArr[0] = c0Var.getAppId();
                    h hVar = hVar;
                    objArr[1] = Integer.valueOf(hVar != null ? hVar.hashCode() : 0);
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandJsApiPayService", "startPay mismatch requestCode, appId:%s, listener.hash[%d]", objArr);
                }
            };
            ((nb0.q) oVar).getClass();
            mq4.z.c((MMActivity) obj, walletJsapiData, i, c00561);
            return oh5.f0.f319900a;
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$10 */
    public class AnonymousClass10 implements di5.l {

        /* renamed from: d */
        public final /* synthetic */ v9 f77634d;

        /* renamed from: e */
        public final /* synthetic */ Intent f77635e;

        public AnonymousClass10(v9 v9Var, Intent intent) {
            v9Var = v9Var;
            intent = intent;
        }

        @Override // di5.l
        public Object invoke(Object obj) {
            MMActivity mMActivity = (MMActivity) obj;
            mMActivity.mmSetOnActivityResultCallback(v9Var);
            oq4.l.o(mMActivity, "wallet_core", ".ui.WalletCheckPwdUI", intent, 65535 & AppBrandJsApiPayService.this.hashCode(), false);
            return oh5.f0.f319900a;
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$11 */
    public class AnonymousClass11 implements di5.l {

        /* renamed from: d */
        public final /* synthetic */ String f77637d;

        /* renamed from: e */
        public final /* synthetic */ Map f77638e;

        /* renamed from: f */
        public final /* synthetic */ g f77639f;

        public AnonymousClass11(AppBrandStatObject appBrandStatObject, String str, Map map, g gVar) {
            this.f77637d = str;
            this.f77638e = map;
            this.f77639f = gVar;
        }

        @Override // di5.l
        public Object invoke(Object obj) {
            AppBrandJsApiPayService appBrandJsApiPayService = AppBrandJsApiPayService.this;
            appBrandJsApiPayService.getClass();
            ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
            int iHashCode = appBrandJsApiPayService.hashCode() & 65535;
            AnonymousClass12 anonymousClass12 = new v9() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.12

                /* renamed from: d */
                public final /* synthetic */ g f77641d;

                public AnonymousClass12(g gVar) {
                    gVar = gVar;
                }

                @Override // com.tencent.mm.ui.qc
                public void mmOnActivityResult(int i16, int i17, Intent intent) {
                    g gVar;
                    Bundle extras;
                    Set<String> setKeySet;
                    if (i16 == (AppBrandJsApiPayService.this.hashCode() & 65535) && (gVar = gVar) != null) {
                        HashMap map = new HashMap();
                        if (intent != null && (extras = intent.getExtras()) != null && (setKeySet = extras.keySet()) != null) {
                            for (String str : setKeySet) {
                                map.put(str, extras.get(str));
                            }
                        }
                        if (i17 == -1) {
                            gVar.a("ok", map);
                        } else if (i17 == 5) {
                            gVar.a("fail", map);
                        } else if (i17 == 0) {
                            gVar.a("cancel", map);
                        }
                    }
                }
            };
            ((nb0.q) oVar).getClass();
            mq4.z.g((MMActivity) obj, this.f77637d, this.f77638e, iHashCode, anonymousClass12);
            return oh5.f0.f319900a;
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$12 */
    class AnonymousClass12 implements v9 {

        /* renamed from: d */
        public final /* synthetic */ g f77641d;

        public AnonymousClass12(g gVar) {
            gVar = gVar;
        }

        @Override // com.tencent.mm.ui.qc
        public void mmOnActivityResult(int i16, int i17, Intent intent) {
            g gVar;
            Bundle extras;
            Set<String> setKeySet;
            if (i16 == (AppBrandJsApiPayService.this.hashCode() & 65535) && (gVar = gVar) != null) {
                HashMap map = new HashMap();
                if (intent != null && (extras = intent.getExtras()) != null && (setKeySet = extras.keySet()) != null) {
                    for (String str : setKeySet) {
                        map.put(str, extras.get(str));
                    }
                }
                if (i17 == -1) {
                    gVar.a("ok", map);
                } else if (i17 == 5) {
                    gVar.a("fail", map);
                } else if (i17 == 0) {
                    gVar.a("cancel", map);
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$1PaySuccessAheadCallbackResultReceiver */
    public class C1PaySuccessAheadCallbackResultReceiver extends ResultReceiver {

        /* renamed from: g */
        public final C1WxPayResultDispatcher f77643g;

        public C1PaySuccessAheadCallbackResultReceiver(AppBrandJsApiPayService appBrandJsApiPayService, C1WxPayResultDispatcher c1WxPayResultDispatcher) {
            super(new Handler(Looper.getMainLooper()));
            this.f77643g = c1WxPayResultDispatcher;
        }

        @Override // android.support.v4.os.ResultReceiver
        public void a(int i16, Bundle bundle) throws JSONException {
            bundle.setClassLoader(WalletJsapiData.class.getClassLoader());
            this.f77643g.a(i16, new Intent().putExtras(bundle), PayResultCallbackReason.SuccessAheadCallback);
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$1WxPayActivityResultAdapter */
    public class C1WxPayActivityResultAdapter {

        /* renamed from: a */
        public final int f77644a;

        /* renamed from: b */
        public final Intent f77645b;

        public C1WxPayActivityResultAdapter(int i16, Intent intent, PayResultCallbackReason payResultCallbackReason) {
            this.f77644a = i16;
            this.f77645b = intent;
        }

        public C1WxPayCallbackResult a() {
            Intent intent = this.f77645b;
            int intExtra = intent != null ? intent.getIntExtra("key_is_clear_failure", -1) : -1;
            HashMap map = new HashMap();
            if (intExtra == 0) {
                map.put("payStatus", "pending");
            } else if (intExtra == 1) {
                map.put("pay_status", "fail");
            }
            if (intent != null) {
                String stringExtra = intent.getStringExtra("key_pay_fail_reason");
                if (!x8.K0(stringExtra)) {
                    map.put("fail_reason", stringExtra);
                }
                String stringExtra2 = intent.getStringExtra("key_pay_completed_data");
                if (!x8.K0(stringExtra2)) {
                    map.put("payCompletedData", stringExtra2);
                }
            }
            int i16 = this.f77644a;
            if (i16 == -1) {
                return new C1WxPayCallbackResult(AppBrandJsApiPayService.this, 1, 0, null, map);
            }
            if (i16 != 5) {
                return new C1WxPayCallbackResult(AppBrandJsApiPayService.this, 3, 0, null, map);
            }
            int intExtra2 = intent.getIntExtra("key_jsapi_pay_err_code", 0);
            String stringExtra3 = intent.getStringExtra("key_jsapi_pay_err_msg");
            boolean z16 = x8.f182599a;
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            String str = stringExtra3;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApiPayService", "errCode: %d, errMsg: %s", Integer.valueOf(intExtra2), str);
            return new C1WxPayCallbackResult(AppBrandJsApiPayService.this, 2, intExtra2, str, map);
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$1WxPayCallbackResult */
    public class C1WxPayCallbackResult {

        /* renamed from: a */
        public final int f77647a;

        /* renamed from: b */
        public final int f77648b;

        /* renamed from: c */
        public final String f77649c;

        /* renamed from: d */
        public final Map f77650d;

        public C1WxPayCallbackResult(AppBrandJsApiPayService appBrandJsApiPayService, int i16, int i17, String str, Map map) {
            this.f77647a = i16;
            this.f77648b = i17;
            this.f77649c = str;
            this.f77650d = map;
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$1WxPayResultDispatcher */
    public class C1WxPayResultDispatcher {

        /* renamed from: a */
        public C1WxPayActivityResultAdapter f77651a;

        /* renamed from: b */
        public final /* synthetic */ h f77652b;

        /* renamed from: c */
        public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.nfc.e f77653c;

        public C1WxPayResultDispatcher(h hVar, com.tencent.mm.plugin.appbrand.jsapi.nfc.e eVar) {
            this.f77652b = hVar;
            this.f77653c = eVar;
        }

        public void a(int i16, Intent intent, PayResultCallbackReason payResultCallbackReason) throws JSONException {
            String str;
            C1WxPayActivityResultAdapter c1WxPayActivityResultAdapter = AppBrandJsApiPayService.this.new C1WxPayActivityResultAdapter(i16, intent, payResultCallbackReason);
            this.f77651a = c1WxPayActivityResultAdapter;
            PayResultCallbackReason payResultCallbackReason2 = PayResultCallbackReason.SuccessAheadCallback;
            if ((payResultCallbackReason == payResultCallbackReason2 || payResultCallbackReason != payResultCallbackReason2) && payResultCallbackReason == payResultCallbackReason2 && (this.f77652b instanceof i)) {
                C1WxPayCallbackResult c1WxPayCallbackResultA = c1WxPayActivityResultAdapter.a();
                i iVar = (i) this.f77652b;
                int i17 = c1WxPayCallbackResultA.f77647a;
                String str2 = c1WxPayCallbackResultA.f77649c;
                Map map = c1WxPayCallbackResultA.f77650d;
                p1 p1Var = (p1) iVar;
                p1Var.getClass();
                if (i17 == 1) {
                    str = "ok";
                } else if (i17 != 2) {
                    str = "fail cancel";
                } else {
                    str = "fail:" + str2;
                }
                String callbackStr = p1Var.f77786e.r(str, map);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestPayment", "onPayResultBeforeUserInteractionEnd result:%d, callbackStr:%s", Integer.valueOf(i17), callbackStr);
                if (p1Var.f77782a.getRuntime() instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.t) {
                    com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.d dVar = ((com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.t) p1Var.f77782a.getRuntime()).X2;
                    com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.x component = (com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.x) p1Var.f77782a;
                    int i18 = p1Var.f77783b;
                    dVar.getClass();
                    kotlin.jvm.internal.o.g(component, "component");
                    kotlin.jvm.internal.o.g(callbackStr, "callbackStr");
                    com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.w wVar = dVar.f80680b;
                    if (wVar == null) {
                        kotlin.jvm.internal.o.o("invokeProcess");
                        throw null;
                    }
                    wVar.b(component, i18, callbackStr);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestPayment", "runtime is FunctionalRuntime", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestPayment", "runtime is normal", null);
                    if (i17 == 1) {
                        r1 r1Var = new r1();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            String str3 = "";
                            String string = map.get("payCompletedData") != null ? map.get("payCompletedData").toString() : "";
                            if (string == null) {
                                string = "";
                            }
                            jSONObject.put("payCompletedData", string);
                            String str4 = p1Var.f77785d;
                            if (str4 != null) {
                                str3 = str4;
                            }
                            jSONObject.put("requestId", str3);
                        } catch (JSONException e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestPayment", "put JSON data error : %s", e16);
                        }
                        r1Var.f76779f = jSONObject.toString();
                        p1Var.f77782a.w(r1Var);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestPayment", "send onPayResultBeforeUserInteractionEndJsApiEvent jsonObject:%s", jSONObject);
                    }
                }
                r61.g gVar = p1Var.f77784c;
                if (gVar != null) {
                    com.tencent.mm.plugin.appbrand.report.model.u0.a(gVar, p1Var.f77782a.getAppId(), callbackStr);
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$2 */
    public class AnonymousClass2 implements ue.k {

        /* renamed from: a */
        public final /* synthetic */ C1WxPayResultDispatcher f77655a;

        public AnonymousClass2(AppBrandJsApiPayService appBrandJsApiPayService, C1WxPayResultDispatcher c1WxPayResultDispatcher) {
            c1WxPayResultDispatcher = c1WxPayResultDispatcher;
        }

        @Override // ue.k
        public void onResult(int i16, Intent intent) throws JSONException {
            PayResultCallbackReason payResultCallbackReason = PayResultCallbackReason.ActivityResult;
            C1WxPayResultDispatcher c1WxPayResultDispatcher = c1WxPayResultDispatcher;
            c1WxPayResultDispatcher.a(i16, intent, payResultCallbackReason);
            com.tencent.mm.plugin.appbrand.jsapi.nfc.e eVar = c1WxPayResultDispatcher.f77653c;
            if (eVar != null) {
                ((y4) eVar).a(true);
            }
            C1WxPayActivityResultAdapter c1WxPayActivityResultAdapter = c1WxPayResultDispatcher.f77651a;
            Objects.requireNonNull(c1WxPayActivityResultAdapter);
            C1WxPayCallbackResult c1WxPayCallbackResultA = c1WxPayActivityResultAdapter.a();
            h hVar = c1WxPayResultDispatcher.f77652b;
            if (hVar != null) {
                hVar.a(c1WxPayCallbackResultA.f77647a, c1WxPayCallbackResultA.f77648b, c1WxPayCallbackResultA.f77649c, c1WxPayCallbackResultA.f77650d);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$3 */
    public class AnonymousClass3 implements v9 {

        /* renamed from: d */
        public final /* synthetic */ h f77656d;

        public AnonymousClass3(h hVar) {
            hVar = hVar;
        }

        @Override // com.tencent.mm.ui.qc
        public void mmOnActivityResult(int i16, int i17, Intent intent) {
            if (i16 != (AppBrandJsApiPayService.this.hashCode() & 65535)) {
                return;
            }
            boolean booleanExtra = intent != null ? intent.getBooleanExtra("is_new_cashier", false) : false;
            h hVar = hVar;
            if (i17 != -1) {
                if (hVar != null) {
                    HashMap map = new HashMap();
                    map.put("is_new_cashier", booleanExtra ? "1" : "0");
                    hVar.a(2, 0, null, map);
                    return;
                }
                return;
            }
            HashMap map2 = new HashMap();
            String stringExtra = intent.getStringExtra("token");
            boolean z16 = x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "";
            }
            String stringExtra2 = intent.getStringExtra("bind_serial");
            String str = stringExtra2 != null ? stringExtra2 : "";
            map2.put("token", stringExtra);
            map2.put("bindSerial", str);
            map2.put("is_new_cashier", booleanExtra ? "1" : "0");
            if (hVar != null) {
                hVar.a(1, 0, null, map2);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$4 */
    public class AnonymousClass4 implements di5.l {

        /* renamed from: d */
        public final /* synthetic */ WalletJsapiData f77658d;

        /* renamed from: e */
        public final /* synthetic */ v9 f77659e;

        public AnonymousClass4(WalletJsapiData walletJsapiData, v9 v9Var) {
            walletJsapiData = walletJsapiData;
            v9Var = v9Var;
        }

        @Override // di5.l
        public Object invoke(Object obj) {
            MMActivity mMActivity = (MMActivity) obj;
            Intent intent = new Intent();
            WalletJsapiData walletJsapiData = walletJsapiData;
            intent.putExtra("appId", walletJsapiData.f181669d);
            intent.putExtra("timeStamp", walletJsapiData.f181673h);
            intent.putExtra("nonceStr", walletJsapiData.f181672g);
            intent.putExtra("packageExt", walletJsapiData.f181674i);
            intent.putExtra("signtype", walletJsapiData.f181671f);
            intent.putExtra("paySignature", walletJsapiData.f181678p);
            intent.putExtra("url", walletJsapiData.f181680r);
            intent.putExtra("pay_scene", walletJsapiData.f181683u);
            mMActivity.mmSetOnActivityResultCallback(v9Var);
            oq4.l.o(mMActivity, "wallet", ".pay.ui.WalletLoanRepaymentUI", intent, 65535 & AppBrandJsApiPayService.this.hashCode(), false);
            return oh5.f0.f319900a;
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$5 */
    public class AnonymousClass5 implements v9 {

        /* renamed from: d */
        public final /* synthetic */ h f77661d;

        public AnonymousClass5(h hVar) {
            hVar = hVar;
        }

        @Override // com.tencent.mm.ui.qc
        public void mmOnActivityResult(int i16, int i17, Intent intent) {
            if (i16 != (AppBrandJsApiPayService.this.hashCode() & 65535)) {
                return;
            }
            h hVar = hVar;
            if (i17 == -1) {
                if (hVar != null) {
                    hVar.a(1, 0, null, null);
                }
            } else if (hVar != null) {
                hVar.a(2, 0, null, null);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$6 */
    public class AnonymousClass6 implements di5.l {

        /* renamed from: d */
        public final /* synthetic */ JSONObject f77663d;

        /* renamed from: e */
        public final /* synthetic */ v9 f77664e;

        public AnonymousClass6(JSONObject jSONObject, v9 v9Var) {
            jSONObject = jSONObject;
            v9Var = v9Var;
        }

        @Override // di5.l
        public Object invoke(Object obj) {
            WalletJsapiData walletJsapiData = new WalletJsapiData(jSONObject);
            walletJsapiData.f181683u = 4;
            ((nb0.q) ((ob0.o) bv4.n0.c(ob0.o.class))).da((MMActivity) obj, walletJsapiData, AppBrandJsApiPayService.this.hashCode() & 65535, v9Var);
            return oh5.f0.f319900a;
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$7 */
    public class AnonymousClass7 implements v9 {

        /* renamed from: d */
        public final /* synthetic */ h f77666d;

        public AnonymousClass7(h hVar) {
            hVar = hVar;
        }

        @Override // com.tencent.mm.ui.qc
        public void mmOnActivityResult(int i16, int i17, Intent intent) {
            if (i16 != (AppBrandJsApiPayService.this.hashCode() & 65535)) {
                return;
            }
            h hVar = hVar;
            if (i17 == -1) {
                if (hVar != null) {
                    hVar.a(1, 0, null, null);
                }
            } else if (i17 == 2) {
                if (hVar != null) {
                    hVar.a(2, 0, intent != null ? intent.getStringExtra("key_result_errmsg") : "", null);
                }
            } else if (hVar != null) {
                hVar.a(3, 0, null, null);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$8 */
    public class AnonymousClass8 implements di5.l {

        /* renamed from: d */
        public final /* synthetic */ v9 f77668d;

        /* renamed from: e */
        public final /* synthetic */ Intent f77669e;

        public AnonymousClass8(v9 v9Var, Intent intent) {
            v9Var = v9Var;
            intent = intent;
        }

        @Override // di5.l
        public Object invoke(Object obj) {
            MMActivity mMActivity = (MMActivity) obj;
            mMActivity.mmSetOnActivityResultCallback(v9Var);
            oq4.l.o(mMActivity, "luckymoney", ".ui.LuckyMoneyBusiReceiveUI", intent, 65535 & AppBrandJsApiPayService.this.hashCode(), false);
            return oh5.f0.f319900a;
        }
    }

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$9 */
    public class AnonymousClass9 implements v9 {

        /* renamed from: d */
        public final /* synthetic */ j f77671d;

        public AnonymousClass9(j jVar) {
            jVar = jVar;
        }

        @Override // com.tencent.mm.ui.qc
        public void mmOnActivityResult(int i16, int i17, Intent intent) {
            if (i16 != (AppBrandJsApiPayService.this.hashCode() & 65535)) {
                return;
            }
            j jVar = jVar;
            if (i17 != -1) {
                if (jVar != null) {
                    jVar.a(false, null);
                    return;
                }
                return;
            }
            String str = "";
            if (intent != null) {
                String stringExtra = intent.getStringExtra("token");
                boolean z16 = x8.f182599a;
                if (stringExtra != null) {
                    str = stringExtra;
                }
            }
            if (TextUtils.isEmpty(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandJsApiPayService", "checkPwdToken is empty, verifyWCPayPassword:fail", null);
                if (jVar != null) {
                    jVar.a(false, null);
                    return;
                }
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandJsApiPayService", "checkPwdToken is valid, verifyWCPayPassword:ok", null);
            if (jVar != null) {
                jVar.a(true, str);
            }
        }
    }

    public enum PayResultCallbackReason {
        SuccessAheadCallback,
        ActivityResult
    }

    public void sendBizRedPacket(Activity activity, AppBrandStatObject appBrandStatObject, JSONObject jSONObject, h hVar) {
        WalletJsapiData walletJsapiData = new WalletJsapiData(jSONObject);
        walletJsapiData.f181684v = 16;
        AnonymousClass7 anonymousClass7 = new v9() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.7

            /* renamed from: d */
            public final /* synthetic */ h f77666d;

            public AnonymousClass7(h hVar2) {
                hVar = hVar2;
            }

            @Override // com.tencent.mm.ui.qc
            public void mmOnActivityResult(int i16, int i17, Intent intent) {
                if (i16 != (AppBrandJsApiPayService.this.hashCode() & 65535)) {
                    return;
                }
                h hVar2 = hVar;
                if (i17 == -1) {
                    if (hVar2 != null) {
                        hVar2.a(1, 0, null, null);
                    }
                } else if (i17 == 2) {
                    if (hVar2 != null) {
                        hVar2.a(2, 0, intent != null ? intent.getStringExtra("key_result_errmsg") : "", null);
                    }
                } else if (hVar2 != null) {
                    hVar2.a(3, 0, null, null);
                }
            }
        };
        Intent intent = new Intent();
        intent.putExtra("key_way", 3);
        intent.putExtra("appId", walletJsapiData.f181669d);
        intent.putExtra("timeStamp", walletJsapiData.f181673h);
        intent.putExtra("nonceStr", walletJsapiData.f181672g);
        intent.putExtra("packageExt", walletJsapiData.f181674i);
        intent.putExtra("signtype", walletJsapiData.f181671f);
        intent.putExtra("paySignature", walletJsapiData.f181678p);
        intent.putExtra("key_static_from_scene", 100004);
        intent.putExtra("url", walletJsapiData.f181680r);
        f.b(activity, new di5.l() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.8

            /* renamed from: d */
            public final /* synthetic */ v9 f77668d;

            /* renamed from: e */
            public final /* synthetic */ Intent f77669e;

            public AnonymousClass8(v9 anonymousClass72, Intent intent2) {
                v9Var = anonymousClass72;
                intent = intent2;
            }

            @Override // di5.l
            public Object invoke(Object obj) {
                MMActivity mMActivity = (MMActivity) obj;
                mMActivity.mmSetOnActivityResultCallback(v9Var);
                oq4.l.o(mMActivity, "luckymoney", ".ui.LuckyMoneyBusiReceiveUI", intent, 65535 & AppBrandJsApiPayService.this.hashCode(), false);
                return oh5.f0.f319900a;
            }
        });
    }

    public void startBindBankcard(Activity activity, AppBrandStatObject appBrandStatObject, JSONObject jSONObject, h hVar) {
        f.b(activity, new di5.l() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.6

            /* renamed from: d */
            public final /* synthetic */ JSONObject f77663d;

            /* renamed from: e */
            public final /* synthetic */ v9 f77664e;

            public AnonymousClass6(JSONObject jSONObject2, v9 v9Var) {
                jSONObject = jSONObject2;
                v9Var = v9Var;
            }

            @Override // di5.l
            public Object invoke(Object obj) {
                WalletJsapiData walletJsapiData = new WalletJsapiData(jSONObject);
                walletJsapiData.f181683u = 4;
                ((nb0.q) ((ob0.o) bv4.n0.c(ob0.o.class))).da((MMActivity) obj, walletJsapiData, AppBrandJsApiPayService.this.hashCode() & 65535, v9Var);
                return oh5.f0.f319900a;
            }
        });
    }

    public boolean startPay(Activity activity, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, AppBrandStatObject appBrandStatObject, JSONObject jSONObject, h hVar, PString pString) {
        WalletJsapiData walletJsapiData = new WalletJsapiData(jSONObject);
        if (appBrandStatObject != null) {
            walletJsapiData.f181684v = WalletJsapiData.a(appBrandStatObject.f82713f, appBrandStatObject.f82716i);
            int i16 = appBrandStatObject.f82713f;
            walletJsapiData.f181686x = i16;
            walletJsapiData.f181685w = appBrandStatObject.f82722r;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandJsApiPayService", "startPay wxAppScene:%d, appId:%s", Integer.valueOf(i16), c0Var.getAppId());
        }
        walletJsapiData.f181682t = 46;
        if (jSONObject.has("pay_scene")) {
            walletJsapiData.f181682t = jSONObject.optInt("pay_scene");
        }
        if (jSONObject.has("amount")) {
            walletJsapiData.f181687y = String.valueOf(jSONObject.optInt("amount"));
        }
        String strOptString = jSONObject.optString("adUxInfo");
        walletJsapiData.H = strOptString;
        he3.a.c("AppBrandRuntime", s1.NAME, strOptString, "data");
        String strOptString2 = jSONObject.optString("commonUxInfo");
        walletJsapiData.I = strOptString2;
        he3.a.d("AppBrandRuntime", s1.NAME, strOptString2, "data");
        pString.value = walletJsapiData.f181674i;
        com.tencent.mm.plugin.appbrand.jsapi.nfc.e eVar = d61.w.f208347c.b(c0Var) ? (com.tencent.mm.plugin.appbrand.jsapi.nfc.e) uc.f.a(com.tencent.mm.plugin.appbrand.jsapi.nfc.e.class) : null;
        int iHashCode = hashCode() & 65535;
        C1WxPayResultDispatcher c1WxPayResultDispatcher = new C1WxPayResultDispatcher(hVar, eVar);
        walletJsapiData.V = com.tencent.mm.plugin.appbrand.ipc.u0.a(new ResultReceiver(this, c1WxPayResultDispatcher) { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.1PaySuccessAheadCallbackResultReceiver

            /* renamed from: g */
            public final C1WxPayResultDispatcher f77643g;

            public C1PaySuccessAheadCallbackResultReceiver(AppBrandJsApiPayService this, C1WxPayResultDispatcher c1WxPayResultDispatcher2) {
                super(new Handler(Looper.getMainLooper()));
                this.f77643g = c1WxPayResultDispatcher2;
            }

            @Override // android.support.v4.os.ResultReceiver
            public void a(int i162, Bundle bundle) throws JSONException {
                bundle.setClassLoader(WalletJsapiData.class.getClassLoader());
                this.f77643g.a(i162, new Intent().putExtras(bundle), PayResultCallbackReason.SuccessAheadCallback);
            }
        }, activity);
        if (c0Var.getRuntime() instanceof k6) {
            walletJsapiData.f181688z = ((k6) c0Var.getRuntime()).w2() ? 1 : 0;
        }
        if (eVar != null) {
            ((y4) eVar).a(false);
        }
        return f.c(activity, new di5.l(this) { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.1

            /* renamed from: d */
            public final /* synthetic */ WalletJsapiData f77628d;

            /* renamed from: e */
            public final /* synthetic */ int f77629e;

            /* renamed from: f */
            public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77630f;

            /* renamed from: g */
            public final /* synthetic */ h f77631g;

            /* renamed from: h */
            public final /* synthetic */ C1WxPayResultDispatcher f77632h;

            /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService$1$1 */
            class C00561 implements v9 {
                public C00561() {
                }

                @Override // com.tencent.mm.ui.qc
                public void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    if (i == i16) {
                        c1WxPayResultDispatcher.a(i17, intent, PayResultCallbackReason.ActivityResult);
                        return;
                    }
                    Object[] objArr = new Object[2];
                    objArr[0] = c0Var.getAppId();
                    h hVar = hVar;
                    objArr[1] = Integer.valueOf(hVar != null ? hVar.hashCode() : 0);
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandJsApiPayService", "startPay mismatch requestCode, appId:%s, listener.hash[%d]", objArr);
                }
            }

            public AnonymousClass1(AppBrandJsApiPayService this, WalletJsapiData walletJsapiData2, int iHashCode2, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var2, h hVar2, C1WxPayResultDispatcher c1WxPayResultDispatcher2) {
                walletJsapiData = walletJsapiData2;
                i = iHashCode2;
                c0Var = c0Var2;
                hVar = hVar2;
                c1WxPayResultDispatcher = c1WxPayResultDispatcher2;
            }

            @Override // di5.l
            public Object invoke(Object obj) {
                ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
                C00561 c00561 = new v9() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.1.1
                    public C00561() {
                    }

                    @Override // com.tencent.mm.ui.qc
                    public void mmOnActivityResult(int i162, int i17, Intent intent) throws JSONException {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (i == i162) {
                            c1WxPayResultDispatcher.a(i17, intent, PayResultCallbackReason.ActivityResult);
                            return;
                        }
                        Object[] objArr = new Object[2];
                        objArr[0] = c0Var.getAppId();
                        h hVar2 = hVar;
                        objArr[1] = Integer.valueOf(hVar2 != null ? hVar2.hashCode() : 0);
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandJsApiPayService", "startPay mismatch requestCode, appId:%s, listener.hash[%d]", objArr);
                    }
                };
                ((nb0.q) oVar).getClass();
                mq4.z.c((MMActivity) obj, walletJsapiData, i, c00561);
                return oh5.f0.f319900a;
            }
        }, new ue.k(this) { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.2

            /* renamed from: a */
            public final /* synthetic */ C1WxPayResultDispatcher f77655a;

            public AnonymousClass2(AppBrandJsApiPayService this, C1WxPayResultDispatcher c1WxPayResultDispatcher2) {
                c1WxPayResultDispatcher = c1WxPayResultDispatcher2;
            }

            @Override // ue.k
            public void onResult(int i162, Intent intent) throws JSONException {
                PayResultCallbackReason payResultCallbackReason = PayResultCallbackReason.ActivityResult;
                C1WxPayResultDispatcher c1WxPayResultDispatcher2 = c1WxPayResultDispatcher;
                c1WxPayResultDispatcher2.a(i162, intent, payResultCallbackReason);
                com.tencent.mm.plugin.appbrand.jsapi.nfc.e eVar2 = c1WxPayResultDispatcher2.f77653c;
                if (eVar2 != null) {
                    ((y4) eVar2).a(true);
                }
                C1WxPayActivityResultAdapter c1WxPayActivityResultAdapter = c1WxPayResultDispatcher2.f77651a;
                Objects.requireNonNull(c1WxPayActivityResultAdapter);
                C1WxPayCallbackResult c1WxPayCallbackResultA = c1WxPayActivityResultAdapter.a();
                h hVar2 = c1WxPayResultDispatcher2.f77652b;
                if (hVar2 != null) {
                    hVar2.a(c1WxPayCallbackResultA.f77647a, c1WxPayCallbackResultA.f77648b, c1WxPayCallbackResultA.f77649c, c1WxPayCallbackResultA.f77650d);
                }
            }
        });
    }

    public void startPayComponent(Activity activity, AppBrandStatObject appBrandStatObject, String str, Map<String, String> map, g gVar) {
        f.b(activity, new di5.l(appBrandStatObject, str, map, gVar) { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.11

            /* renamed from: d */
            public final /* synthetic */ String f77637d;

            /* renamed from: e */
            public final /* synthetic */ Map f77638e;

            /* renamed from: f */
            public final /* synthetic */ g f77639f;

            public AnonymousClass11(AppBrandStatObject appBrandStatObject2, String str2, Map map2, g gVar2) {
                this.f77637d = str2;
                this.f77638e = map2;
                this.f77639f = gVar2;
            }

            @Override // di5.l
            public Object invoke(Object obj) {
                AppBrandJsApiPayService appBrandJsApiPayService = AppBrandJsApiPayService.this;
                appBrandJsApiPayService.getClass();
                ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
                int iHashCode = appBrandJsApiPayService.hashCode() & 65535;
                AnonymousClass12 anonymousClass12 = new v9() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.12

                    /* renamed from: d */
                    public final /* synthetic */ g f77641d;

                    public AnonymousClass12(g gVar2) {
                        gVar = gVar2;
                    }

                    @Override // com.tencent.mm.ui.qc
                    public void mmOnActivityResult(int i16, int i17, Intent intent) {
                        g gVar2;
                        Bundle extras;
                        Set<String> setKeySet;
                        if (i16 == (AppBrandJsApiPayService.this.hashCode() & 65535) && (gVar2 = gVar) != null) {
                            HashMap map2 = new HashMap();
                            if (intent != null && (extras = intent.getExtras()) != null && (setKeySet = extras.keySet()) != null) {
                                for (String str2 : setKeySet) {
                                    map2.put(str2, extras.get(str2));
                                }
                            }
                            if (i17 == -1) {
                                gVar2.a("ok", map2);
                            } else if (i17 == 5) {
                                gVar2.a("fail", map2);
                            } else if (i17 == 0) {
                                gVar2.a("cancel", map2);
                            }
                        }
                    }
                };
                ((nb0.q) oVar).getClass();
                mq4.z.g((MMActivity) obj, this.f77637d, this.f77638e, iHashCode, anonymousClass12);
                return oh5.f0.f319900a;
            }
        });
    }

    public boolean startPayToBank(Activity activity, AppBrandStatObject appBrandStatObject, JSONObject jSONObject, h hVar) {
        WalletJsapiData walletJsapiData = new WalletJsapiData(jSONObject);
        if (appBrandStatObject != null) {
            walletJsapiData.f181684v = WalletJsapiData.a(appBrandStatObject.f82713f, appBrandStatObject.f82716i);
            walletJsapiData.f181686x = appBrandStatObject.f82713f;
        }
        walletJsapiData.f181682t = 46;
        return f.b(activity, new di5.l() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.4

            /* renamed from: d */
            public final /* synthetic */ WalletJsapiData f77658d;

            /* renamed from: e */
            public final /* synthetic */ v9 f77659e;

            public AnonymousClass4(WalletJsapiData walletJsapiData2, v9 v9Var) {
                walletJsapiData = walletJsapiData2;
                v9Var = v9Var;
            }

            @Override // di5.l
            public Object invoke(Object obj) {
                MMActivity mMActivity = (MMActivity) obj;
                Intent intent = new Intent();
                WalletJsapiData walletJsapiData2 = walletJsapiData;
                intent.putExtra("appId", walletJsapiData2.f181669d);
                intent.putExtra("timeStamp", walletJsapiData2.f181673h);
                intent.putExtra("nonceStr", walletJsapiData2.f181672g);
                intent.putExtra("packageExt", walletJsapiData2.f181674i);
                intent.putExtra("signtype", walletJsapiData2.f181671f);
                intent.putExtra("paySignature", walletJsapiData2.f181678p);
                intent.putExtra("url", walletJsapiData2.f181680r);
                intent.putExtra("pay_scene", walletJsapiData2.f181683u);
                mMActivity.mmSetOnActivityResultCallback(v9Var);
                oq4.l.o(mMActivity, "wallet", ".pay.ui.WalletLoanRepaymentUI", intent, 65535 & AppBrandJsApiPayService.this.hashCode(), false);
                return oh5.f0.f319900a;
            }
        });
    }

    public void verifyPassword(Activity activity, AppBrandStatObject appBrandStatObject, JSONObject jSONObject, j jVar) {
        AnonymousClass9 anonymousClass9 = new v9() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.9

            /* renamed from: d */
            public final /* synthetic */ j f77671d;

            public AnonymousClass9(j jVar2) {
                jVar = jVar2;
            }

            @Override // com.tencent.mm.ui.qc
            public void mmOnActivityResult(int i16, int i17, Intent intent) {
                if (i16 != (AppBrandJsApiPayService.this.hashCode() & 65535)) {
                    return;
                }
                j jVar2 = jVar;
                if (i17 != -1) {
                    if (jVar2 != null) {
                        jVar2.a(false, null);
                        return;
                    }
                    return;
                }
                String str = "";
                if (intent != null) {
                    String stringExtra = intent.getStringExtra("token");
                    boolean z16 = x8.f182599a;
                    if (stringExtra != null) {
                        str = stringExtra;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandJsApiPayService", "checkPwdToken is empty, verifyWCPayPassword:fail", null);
                    if (jVar2 != null) {
                        jVar2.a(false, null);
                        return;
                    }
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandJsApiPayService", "checkPwdToken is valid, verifyWCPayPassword:ok", null);
                if (jVar2 != null) {
                    jVar2.a(true, str);
                }
            }
        };
        WalletJsapiData walletJsapiData = new WalletJsapiData(jSONObject);
        Intent intent = new Intent();
        intent.putExtra("appId", walletJsapiData.f181669d);
        intent.putExtra("timeStamp", walletJsapiData.f181673h);
        intent.putExtra("nonceStr", walletJsapiData.f181672g);
        intent.putExtra("packageExt", walletJsapiData.f181674i);
        intent.putExtra("signtype", walletJsapiData.f181671f);
        intent.putExtra("paySignature", walletJsapiData.f181678p);
        intent.putExtra("url", walletJsapiData.f181680r);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        f.b(activity, new di5.l() { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.AppBrandJsApiPayService.10

            /* renamed from: d */
            public final /* synthetic */ v9 f77634d;

            /* renamed from: e */
            public final /* synthetic */ Intent f77635e;

            public AnonymousClass10(v9 anonymousClass92, Intent intent2) {
                v9Var = anonymousClass92;
                intent = intent2;
            }

            @Override // di5.l
            public Object invoke(Object obj) {
                MMActivity mMActivity = (MMActivity) obj;
                mMActivity.mmSetOnActivityResultCallback(v9Var);
                oq4.l.o(mMActivity, "wallet_core", ".ui.WalletCheckPwdUI", intent, 65535 & AppBrandJsApiPayService.this.hashCode(), false);
                return oh5.f0.f319900a;
            }
        });
    }
}

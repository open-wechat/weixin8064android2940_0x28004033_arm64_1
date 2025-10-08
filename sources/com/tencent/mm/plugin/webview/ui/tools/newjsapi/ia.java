package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.autogen.events.ScanBankCardResultEvent;
import com.tencent.mm.autogen.events.ScanQRCodeOprationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import dl.qs;
import java.util.HashMap;
import java.util.regex.Pattern;

/* loaded from: classes12.dex */
public final class ia extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ia f176119d = new ia();

    /* renamed from: e, reason: collision with root package name */
    public static IListener f176120e = null;

    /* renamed from: f, reason: collision with root package name */
    public static IListener f176121f = null;

    /* renamed from: g, reason: collision with root package name */
    public static String f176122g = "";

    /* renamed from: h, reason: collision with root package name */
    public static String f176123h = "";

    /* renamed from: i, reason: collision with root package name */
    public static boolean f176124i = false;

    /* renamed from: m, reason: collision with root package name */
    public static String f176125m = "";

    @Override // gj4.q2
    public boolean a(final gj4.j env, final gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean z16 = env.f247396a instanceof Activity;
        gj4.g gVar = env.f247399d;
        if (!z16 || !(gVar instanceof gj4.m)) {
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiScanBankCard", "context error!", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, context error", null);
            return false;
        }
        if (((HashMap) msg.f247333a).isEmpty()) {
            String str = msg.f247558c;
            HashMap map = new HashMap();
            map.put("err_msg", "fail");
            map.put("err_code", 10001);
            map.put("scanResult", "");
            gVar.c(str, "scanBankCard:fail", map);
            return false;
        }
        if (!((HashMap) msg.f247333a).containsKey("certPem") || !((HashMap) msg.f247333a).containsKey("baseRequest")) {
            String str2 = msg.f247558c;
            HashMap map2 = new HashMap();
            map2.put("err_msg", "fail");
            map2.put("err_code", 10001);
            map2.put("scanResult", "");
            gVar.c(str2, "scanBankCard:fail", map2);
            return false;
        }
        Object obj = ((HashMap) msg.f247333a).get("trueName");
        String str3 = obj instanceof String ? (String) obj : null;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        f176123h = str3;
        Object obj2 = ((HashMap) msg.f247333a).get("useHttp");
        String str4 = obj2 instanceof String ? (String) obj2 : null;
        if (str4 == null) {
            str4 = "false";
        }
        f176124i = com.tencent.mm.sdk.platformtools.x8.y(str4, false);
        Object obj3 = ((HashMap) msg.f247333a).get("certPem");
        String str5 = obj3 instanceof String ? (String) obj3 : null;
        if (str5 == null) {
            str5 = "";
        }
        f176122g = str5;
        Object obj4 = ((HashMap) msg.f247333a).get("baseRequest");
        String str6 = obj4 instanceof String ? (String) obj4 : null;
        f176125m = str6 != null ? str6 : "";
        int i17 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiScanBankCard", "Start Scan", null);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f176120e = new IListener<ScanBankCardResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.newjsapi.JsApiScanBankCard$startScan$1
            {
                this.__eventId = 96068484;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ScanBankCardResultEvent event = (ScanBankCardResultEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                qs qsVar = event.f52073g;
                boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(qsVar.f213947a);
                gj4.y2 y2Var = msg;
                gj4.j jVar = env;
                if (zK0) {
                    IListener iListener = ia.f176120e;
                    if (iListener != null) {
                        iListener.dead();
                    }
                    gj4.g gVar2 = jVar.f247399d;
                    String str7 = y2Var.f247558c;
                    HashMap map3 = new HashMap();
                    map3.put("err_msg", "fail");
                    map3.put("err_code", 10002);
                    map3.put("scanResult", "");
                    gVar2.c(str7, "scanBankCard:fail", map3);
                    return false;
                }
                String cardId = qsVar.f213947a;
                kotlin.jvm.internal.o.f(cardId, "cardId");
                Pattern patternCompile = Pattern.compile("-");
                kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                String strReplaceAll = patternCompile.matcher(cardId).replaceAll(" ");
                kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
                String strConcat = "scan success: ".concat(strReplaceAll);
                int i18 = uk.b.f373543a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiScanBankCard", strConcat, null);
                gj4.g gVar3 = jVar.f247399d;
                String str8 = y2Var.f247558c;
                HashMap map4 = new HashMap();
                map4.put("err_msg", "ok");
                map4.put("err_code", 0);
                map4.put("scanResult", strReplaceAll);
                gVar3.c(str8, "scanBankCard:ok", map4);
                IListener iListener2 = ia.f176120e;
                if (iListener2 != null) {
                    iListener2.dead();
                }
                return true;
            }
        };
        f176121f = new IListener<ScanQRCodeOprationEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.newjsapi.JsApiScanBankCard$startScan$2
            {
                this.__eventId = 2058274619;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ScanQRCodeOprationEvent event = (ScanQRCodeOprationEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                int i18 = event.f52080g.f214601a;
                gj4.y2 y2Var = msg;
                gj4.j jVar = env;
                if (i18 == 1) {
                    gj4.g gVar2 = jVar.f247399d;
                    String str7 = y2Var.f247558c;
                    HashMap map3 = new HashMap();
                    map3.put("err_msg", "cancel");
                    map3.put("err_code", Integer.valueOf(CodecError.CONFIG_SURFACE_NULL));
                    map3.put("scanResult", "");
                    gVar2.c(str7, "scanBankCard:cancel", map3);
                } else {
                    gj4.g gVar3 = jVar.f247399d;
                    String str8 = y2Var.f247558c;
                    HashMap map4 = new HashMap();
                    map4.put("err_msg", "fail");
                    map4.put("err_code", 10002);
                    map4.put("scanResult", "");
                    gVar3.c(str8, "scanBankCard:fail", map4);
                }
                IListener iListener = ia.f176121f;
                if (iListener != null) {
                    iListener.dead();
                }
                return true;
            }
        };
        IListener iListener = f176120e;
        if (iListener != null) {
            iListener.alive();
        }
        IListener iListener2 = f176121f;
        if (iListener2 != null) {
            iListener2.alive();
        }
        Intent intent = new Intent();
        intent.putExtra("BaseScanUI_select_scan_mode", 7);
        intent.putExtra("scan_bankcard_with_confirm_ui", true);
        intent.putExtra("scan_bankcard_use_http", f176124i);
        intent.putExtra("bank_card_owner", f176123h);
        intent.putExtra("scan_bankcard_cert_pem", f176122g);
        intent.putExtra("scan_bankcard_baserequest", f176125m);
        oq4.l.j(env.f247396a, "scanner", ".ui.ScanCardUI", intent, null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 512;
    }

    @Override // gj4.q2
    public String c() {
        return "scanBankCard";
    }
}

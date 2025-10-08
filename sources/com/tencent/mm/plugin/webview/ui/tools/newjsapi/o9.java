package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.net.Uri;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class o9 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o9 f176291d = new o9();

    /* renamed from: e, reason: collision with root package name */
    public static com.tencent.mm.ui.widget.dialog.c4 f176292e;

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f176293f;

    static {
        HashMap map = new HashMap();
        map.put("websearch", "9");
        map.put("h5", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
        map.put("liteapp", "17");
        map.put("weapp", "7");
        map.put("finder", "16");
        f176293f = map;
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String str;
        s44.d1 d1Var;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean zF = s44.r1.f();
        gj4.g gVar = env.f247399d;
        if (!zF) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail_not_support", null);
            return false;
        }
        Object obj = ((HashMap) msg.f247333a).get("liteAppId");
        String str2 = obj instanceof String ? (String) obj : null;
        str = "";
        if (str2 == null || str2.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPublishTextState", "handleMsg: js", null);
            Object obj2 = ((HashMap) msg.f247333a).get("sourceId");
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = ((HashMap) msg.f247333a).get("sourceActivityId");
            String str4 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = ((HashMap) msg.f247333a).get("sourceVerifyInfo");
            String str5 = obj4 instanceof String ? (String) obj4 : null;
            Object obj5 = ((HashMap) msg.f247333a).get("sourceName");
            String str6 = obj5 instanceof String ? (String) obj5 : null;
            Object obj6 = ((HashMap) msg.f247333a).get("sourceIconURL");
            String str7 = obj6 instanceof String ? (String) obj6 : null;
            Object obj7 = ((HashMap) msg.f247333a).get("iconId");
            String str8 = obj7 instanceof String ? (String) obj7 : null;
            Object obj8 = ((HashMap) msg.f247333a).get("customIconDesc");
            String str9 = obj8 instanceof String ? (String) obj8 : null;
            String str10 = str9 == null ? str : str9;
            Object obj9 = ((HashMap) msg.f247333a).get("image");
            String str11 = obj9 instanceof String ? (String) obj9 : null;
            Object obj10 = ((HashMap) msg.f247333a).get("desc");
            String str12 = obj10 instanceof String ? (String) obj10 : null;
            Object obj11 = ((HashMap) msg.f247333a).get("jumpJSON");
            String str13 = obj11 instanceof String ? (String) obj11 : null;
            Object obj12 = ((HashMap) msg.f247333a).get("hideToast");
            String str14 = obj12 instanceof String ? (String) obj12 : null;
            boolean z16 = str14 != null && Integer.parseInt(str14) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPublishTextState", "publishTextState params:" + msg.f247333a, null);
            List listF = f(str13);
            if (g(str3, str6, str7, listF)) {
                s44.c1 c1Var = new s44.c1();
                c1Var.b(str8);
                d1Var = c1Var.f351811a;
                d1Var.f218980d.f219018g.f219268i = str10;
                c1Var.g(str6);
                c1Var.f(str3);
                c1Var.d(str4);
                c1Var.h(str5);
                c1Var.e(str7);
                d1Var.f218981e = str11;
                c1Var.a(str12);
                c1Var.c(listF);
                d1Var.f218995v = z16;
            } else {
                d1Var = null;
                gVar.c(msg.f247558c, msg.f247564i + ":fail_invalid_arguments", null);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPublishTextState", "fail_invalid_arguments", null);
            }
            s44.d1 d1Var2 = d1Var;
            if (d1Var2 == null) {
                return false;
            }
            e(env, msg, d1Var2);
            return true;
        }
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail_run_subprocess", null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPublishTextState", "fail_run_subprocess", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPublishTextState", "handleMsg: lite app id=" + str2, null);
        n9 n9Var = new n9(env, msg);
        Object obj13 = ((HashMap) msg.f247333a).get("liteAppId");
        String str15 = obj13 instanceof String ? (String) obj13 : null;
        e64.q0 q0Var = new e64.q0();
        Object obj14 = ((HashMap) msg.f247333a).get("sourceName");
        String str16 = obj14 instanceof String ? (String) obj14 : null;
        Object obj15 = ((HashMap) msg.f247333a).get("sourceIconURL");
        String str17 = obj15 instanceof String ? (String) obj15 : null;
        Object obj16 = ((HashMap) msg.f247333a).get("sourceVerifyInfo");
        String str18 = obj16 instanceof String ? (String) obj16 : null;
        if (str18 == null) {
            str18 = str;
        }
        Object obj17 = ((HashMap) msg.f247333a).get("iconId");
        String str19 = obj17 instanceof String ? (String) obj17 : null;
        Object obj18 = ((HashMap) msg.f247333a).get("customIconDesc");
        String str20 = obj18 instanceof String ? (String) obj18 : null;
        str = str20 != null ? str20 : "";
        Object obj19 = ((HashMap) msg.f247333a).get("image");
        String str21 = obj19 instanceof String ? (String) obj19 : null;
        Object obj20 = ((HashMap) msg.f247333a).get("desc");
        String str22 = obj20 instanceof String ? (String) obj20 : null;
        Object obj21 = ((HashMap) msg.f247333a).get("hideToast");
        String str23 = obj21 instanceof String ? (String) obj21 : null;
        boolean z17 = str23 != null && Integer.parseInt(str23) == 1;
        Object obj22 = ((HashMap) msg.f247333a).get("jumpJSON");
        String str24 = obj22 instanceof String ? (String) obj22 : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPublishTextState", "publishTextState params:" + msg.f247333a, null);
        List listF2 = f(str24);
        q0Var.f219307d = str16;
        q0Var.f219308e = str17;
        q0Var.f219309f = str19;
        q0Var.f219310g = str21;
        q0Var.f219311h = str22;
        q0Var.f219312i = z17;
        q0Var.f219314n = str18;
        q0Var.f219313m.addAll(listF2);
        e64.c cVar = new e64.c();
        cVar.f219044d = str15;
        cVar.f219045e = q0Var;
        Context context = env.f247396a;
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = is4.a.r(context, R.string.f46576zq);
        b4Var.f198357g = 2;
        b4Var.f198355e = false;
        f176292e = b4Var.c();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 29559;
        lVar.f66576c = " /cgi-bin/micromsg-bin/liteapp/liteapp_checktextstate";
        lVar.f66574a = cVar;
        lVar.f66575b = new e64.d();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        iVar.j().K(new k9(env, msg, n9Var, str19, str, str21, str22, z17));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return v2helper.EMethodSetSpkEnhance;
    }

    @Override // gj4.q2
    public String c() {
        return "publishTextState";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(gj4.j r4, gj4.y2 r5, s44.d1 r6) {
        /*
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "KEY_REQUEST_DATA"
            byte[] r6 = r6.toByteArray()
            r0.putByteArray(r1, r6)
            com.tencent.mm.plugin.webview.ui.tools.newjsapi.m9 r6 = new com.tencent.mm.plugin.webview.ui.tools.newjsapi.m9
            r6.<init>(r4, r5)
            boolean r5 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r5 != 0) goto L2d
            java.lang.Class<iw1.e0> r5 = iw1.e0.class
            bv4.m r5 = bv4.n0.c(r5)
            iw1.e0 r5 = (iw1.e0) r5
            iw1.d0 r1 = iw1.d0.clicfg_text_status_jsapi_subprocess
            oy1.e r5 = (oy1.e) r5
            r2 = 1
            int r5 = r5.sa(r1, r2)
            if (r5 != r2) goto L2d
            goto L2e
        L2d:
            r2 = 0
        L2e:
            if (r2 == 0) goto L63
            android.content.Context r5 = r4.f247396a
            boolean r5 = r5 instanceof com.tencent.mm.ui.MMFragmentActivity
            if (r5 == 0) goto L63
            r5 = 0
            java.lang.String r1 = "MicroMsg.JsApiPublishTextState"
            java.lang.String r2 = "user LuggageActivityHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r5)
            android.content.Context r5 = r4.f247396a
            java.lang.String r1 = "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity"
            kotlin.jvm.internal.o.e(r5, r1)
            com.tencent.mm.ui.MMFragmentActivity r5 = (com.tencent.mm.ui.MMFragmentActivity) r5
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            r1.putExtras(r0)
            android.content.Context r4 = r4.f247396a
            java.lang.Class<com.tencent.mm.plugin.webview.stub.WebViewPublishTextStateUI> r0 = com.tencent.mm.plugin.webview.stub.WebViewPublishTextStateUI.class
            r1.setClass(r4, r0)
            com.tencent.mm.plugin.webview.ui.tools.newjsapi.l9 r4 = new com.tencent.mm.plugin.webview.ui.tools.newjsapi.l9
            r4.<init>(r6)
            r6 = 1000(0x3e8, float:1.401E-42)
            r5.mmStartActivityForResult(r4, r1, r6)
            goto L6a
        L63:
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.z9.f182649a
            java.lang.Class<com.tencent.mm.plugin.webview.ui.tools.newjsapi.j9> r5 = com.tencent.mm.plugin.webview.ui.tools.newjsapi.j9.class
            com.tencent.mm.ipcinvoker.extension.l.a(r4, r0, r5, r6)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.o9.e(gj4.j, gj4.y2, s44.d1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02c0 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:10:0x001c, B:12:0x0029, B:15:0x0030, B:17:0x0036, B:109:0x02c0, B:116:0x02ce, B:122:0x02da, B:104:0x02ae), top: B:133:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List f(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.o9.f(java.lang.String):java.util.List");
    }

    public final boolean g(String str, String str2, String str3, List jumpInfos) {
        kotlin.jvm.internal.o.g(jumpInfos, "jumpInfos");
        if (str == null || wk5.n0.K(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPublishTextState", "invalid sourceId", null);
            return false;
        }
        if (str2 == null || wk5.n0.K(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPublishTextState", "invalid sourceName", null);
            return false;
        }
        if (str3 == null || wk5.n0.K(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPublishTextState", "invalid sourceIconUrl", null);
            return false;
        }
        if (!jumpInfos.isEmpty()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPublishTextState", "invalid jumpInfos", null);
        return false;
    }

    public final String h(Uri uri, String str) throws UnsupportedEncodingException {
        String queryParameter = uri.getQueryParameter(str);
        if (queryParameter == null) {
            return "";
        }
        String strDecode = URLDecoder.decode(queryParameter, rv.f32703b);
        kotlin.jvm.internal.o.f(strDecode, "decode(...)");
        return strDecode;
    }
}

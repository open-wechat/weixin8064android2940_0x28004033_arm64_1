package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.h64;
import wq4.i64;

/* loaded from: classes6.dex */
public final class w4 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w4 f176467d = new w4();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        Uri uri;
        String strA0;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Map map = msg.f247333a;
        boolean z16 = map == null || map.isEmpty();
        gj4.g gVar = env.f247399d;
        if (z16) {
            String callbackId = msg.f247558c;
            kotlin.jvm.internal.o.f(callbackId, "callbackId");
            e(gVar, callbackId, "launchAppByScheme:fail", "params dic is invalid");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchAppByScheme", "schemeUrl is nil for launchAppByScheme", null);
            return true;
        }
        Object obj = map.get("schemeUrl");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchAppByScheme", "schemeUrl is nil for launchAppByScheme", null);
            String callbackId2 = msg.f247558c;
            kotlin.jvm.internal.o.f(callbackId2, "callbackId");
            e(gVar, callbackId2, "launchAppByScheme:fail", "schemeUrl is null");
            return true;
        }
        try {
            uri = Uri.parse(str);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchAppByScheme", "schemeUri is not valid:" + str, null);
            uri = null;
        }
        if (uri == null) {
            String callbackId3 = msg.f247558c;
            kotlin.jvm.internal.o.f(callbackId3, "callbackId");
            e(gVar, callbackId3, "launchAppByScheme:fail", "schemeUrl is invalid");
            return true;
        }
        yb0.m2 m2VarA = env.a();
        com.tencent.mm.plugin.webview.core.q0 q0Var = m2VarA instanceof com.tencent.mm.plugin.webview.core.q0 ? (com.tencent.mm.plugin.webview.core.q0) m2VarA : null;
        com.tencent.mm.plugin.webview.core.y0 y0Var = q0Var != null ? q0Var.f171883b0 : null;
        if (y0Var != null) {
            Point point = y0Var.f171989a;
            if ((point.x == 0 && point.y == 0) ? false : true) {
                com.tencent.mm.plugin.webview.permission.d dVarP = q0Var.P();
                int i16 = dVarP.f173336j;
                String str2 = dVarP.f173332f;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = dVarP.f173348v;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = dVarP.A;
                if (str4 == null) {
                    str4 = "";
                }
                int i17 = dVarP.F;
                Uri uri2 = uri;
                int i18 = dVarP.G;
                int iD = dVarP.d();
                int i19 = dVarP.f173329c;
                long j16 = y0Var.f171990b;
                long jCurrentTimeMillis = j16 > 0 ? System.currentTimeMillis() - j16 : 0L;
                h64 h64Var = new h64();
                h64Var.f400568d = i19;
                yb0.m2 m2VarA2 = env.a();
                if (m2VarA2 == null || (strA0 = ((com.tencent.mm.plugin.webview.core.q0) m2VarA2).a0()) == null) {
                    strA0 = "";
                }
                h64Var.f400569e = strA0;
                h64Var.f400570f = str;
                h64Var.f400582u = i16;
                h64Var.f400572h = str2;
                h64Var.f400573i = str3;
                h64Var.f400574m = str4;
                h64Var.f400575n = i17;
                h64Var.f400576o = i18;
                h64Var.f400577p = iD;
                h64Var.f400579r = jCurrentTimeMillis;
                h64Var.f400580s = point.x;
                h64Var.f400581t = point.y;
                h64Var.f400578q = 1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchAppByScheme", "do MMNewCheckLaunchAppReq, scene:" + h64Var.f400568d + ", content_type:" + h64Var.f400575n + ", appmsg_inner_type:" + h64Var.f400576o + ", scheme_url:" + h64Var.f400570f, null);
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = h64Var;
                lVar.f66575b = new i64();
                lVar.f66576c = "/cgi-bin/micromsg-bin/newchecklaunchapp";
                lVar.f66577d = 9558;
                Context activityContextIfHas = env.f247396a;
                if (!(activityContextIfHas instanceof Activity)) {
                    activityContextIfHas = q0Var.f171880a.getActivityContextIfHas();
                }
                com.tencent.mm.ipcinvoker.wx_extension.x xVar = (com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class);
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                WeakReference weakReference = new WeakReference(activityContextIfHas);
                String callbackId4 = msg.f247558c;
                kotlin.jvm.internal.o.f(callbackId4, "callbackId");
                ((z30.i) xVar).aa(oVarA, new v4(weakReference, callbackId4, uri2, new WeakReference(gVar)));
                return true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchAppByScheme", "launchAppByScheme fail not click webview", null);
        String callbackId5 = msg.f247558c;
        kotlin.jvm.internal.o.f(callbackId5, "callbackId");
        e(gVar, callbackId5, "launchAppByScheme:fail", "can not launch app without user interaction");
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return s51.p.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "launchAppByScheme";
    }

    public final void e(gj4.g gVar, String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("err_desc", str3);
        gVar.c(str, str2, linkedHashMap);
    }
}

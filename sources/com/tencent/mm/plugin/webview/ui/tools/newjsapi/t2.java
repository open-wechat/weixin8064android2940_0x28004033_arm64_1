package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.internal.Constants;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class t2 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final t2 f176401d = new t2();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("action");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleDeviceInfo", "handleDeviceInfo action=%s", str);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        gj4.g gVar = env.f247399d;
        if (zK0) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail action is empty", null);
            return true;
        }
        if (kotlin.jvm.internal.o.b("enableSwipeBackGesture", str)) {
            Context context = env.f247396a;
            WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
            if (webViewUI != null) {
                boolean zY = com.tencent.mm.sdk.platformtools.x8.y((String) msg.f247333a.get("enable"), true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleDeviceInfo", "enableSwipeBackGesture " + zY, null);
                webViewUI.getSwipeBackLayout().setEnableGesture(zY);
            }
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        }
        int i16 = 90;
        int i17 = 0;
        if (kotlin.jvm.internal.o.b("enableFullScreen", str)) {
            boolean zY2 = com.tencent.mm.sdk.platformtools.x8.y((String) msg.f247333a.get("enable"), false);
            Object obj = env.f247396a;
            if (obj instanceof tk4.a) {
                if (zY2) {
                    int iO = com.tencent.mm.sdk.platformtools.x8.O((String) msg.f247333a.get("orientation"), 0);
                    if (iO != -90) {
                        if (iO == 90) {
                        }
                        Object obj2 = env.f247396a;
                        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.video.samelayer.IWebViewUIFullScreen");
                        ((tk4.a) obj2).C0(null, i17);
                    } else {
                        i16 = -90;
                    }
                    i17 = i16;
                    Object obj22 = env.f247396a;
                    kotlin.jvm.internal.o.e(obj22, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.video.samelayer.IWebViewUIFullScreen");
                    ((tk4.a) obj22).C0(null, i17);
                } else {
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.video.samelayer.IWebViewUIFullScreen");
                    ((tk4.a) obj).V();
                }
            }
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        }
        if (kotlin.jvm.internal.o.b("setOrientation", str)) {
            int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) msg.f247333a.get("orientation"), 0);
            boolean zY3 = com.tencent.mm.sdk.platformtools.x8.y((String) msg.f247333a.get("lock"), true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleDeviceInfo", "setOrientation orientation=" + iO2 + ", lock=" + zY3, null);
            Context context2 = env.f247396a;
            if (context2 instanceof tk4.a) {
                if (zY3) {
                    Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                    if (activity != null) {
                        if (iO2 == -90) {
                            activity.setRequestedOrientation(8);
                        } else if (iO2 != 90) {
                            activity.setRequestedOrientation(1);
                        } else {
                            activity.setRequestedOrientation(0);
                        }
                    }
                } else {
                    Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
                    if (activity2 != null) {
                        activity2.setRequestedOrientation(-1);
                    }
                }
            }
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        }
        if (kotlin.jvm.internal.o.b(x61.x0.NAME, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleDeviceInfo", x61.x0.NAME, null);
            float F = (float) com.tencent.mm.sdk.platformtools.x8.F((String) msg.f247333a.get("data"), 0.0d);
            if (F < 0.0f || F > 1.0f) {
                return false;
            }
            Context context3 = env.f247396a;
            Activity activity3 = context3 instanceof Activity ? (Activity) context3 : null;
            if (activity3 != null) {
                ah0.v.V(new s2(activity3, F, env, msg));
                return true;
            }
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return true;
        }
        if (kotlin.jvm.internal.o.b(x61.j0.NAME, str)) {
            Context context4 = env.f247396a;
            Activity activity4 = context4 instanceof Activity ? (Activity) context4 : null;
            if (activity4 != null) {
                ah0.v.V(new o2(activity4, env, msg));
                return true;
            }
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return false;
        }
        if (kotlin.jvm.internal.o.b("setScreenBrightness", str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleDeviceInfo", "setScreenBrightness", null);
            float F2 = (float) com.tencent.mm.sdk.platformtools.x8.F((String) msg.f247333a.get("data"), 0.0d);
            if (F2 < 0.0f || F2 > 1.0f) {
                return false;
            }
            Context context5 = env.f247396a;
            if ((context5 instanceof Activity ? (Activity) context5 : null) == null) {
                gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
                return true;
            }
            ah0.v.V(new r2(env, F2));
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        }
        if (kotlin.jvm.internal.o.b(x61.b0.NAME, str)) {
            Context context6 = env.f247396a;
            Activity activity5 = context6 instanceof Activity ? (Activity) context6 : null;
            if (activity5 != null) {
                ah0.v.V(new m2(activity5, env, msg));
                return true;
            }
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return false;
        }
        if (kotlin.jvm.internal.o.b("getSafeAreaInsets", str)) {
            Context context7 = env.f247396a;
            Activity activity6 = context7 instanceof Activity ? (Activity) context7 : null;
            if (activity6 != null) {
                ah0.v.V(new l2(activity6, env, msg));
                return true;
            }
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return false;
        }
        if (kotlin.jvm.internal.o.b("getStatusBarAndActionBarHeight", str)) {
            ah0.v.V(new n2(env, msg));
            return true;
        }
        if (!kotlin.jvm.internal.o.b("hideKeyBoard", str)) {
            if (!kotlin.jvm.internal.o.b("getSystemScale", str)) {
                return false;
            }
            HashMap map = new HashMap();
            map.put("systemScale", Float.valueOf(js4.e.f284028g));
            MMWebView mMWebView = env.f247400e;
            map.put(Constants.PARAM_DENSITY, Float.valueOf(mMWebView != null ? mMWebView.getMMDensity() : 0.0f));
            gVar.c(msg.f247558c, msg.f247564i + ":ok", map);
            return false;
        }
        Context context8 = env.f247396a;
        WebViewUI webViewUI2 = context8 instanceof WebViewUI ? (WebViewUI) context8 : null;
        if (webViewUI2 != null) {
            ah0.v.V(new p2(webViewUI2, env, msg));
            return true;
        }
        Activity activityA = mt4.a.a(context8);
        if (activityA != null) {
            activityA.runOnUiThread(new q2(activityA, env, msg));
            return true;
        }
        gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
        return false;
    }

    @Override // gj4.q2
    public int b() {
        return r41.e.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "handleDeviceInfo";
    }
}

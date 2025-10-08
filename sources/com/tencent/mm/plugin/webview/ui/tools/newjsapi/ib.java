package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class ib extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ib f176126d = new ib();

    /* renamed from: e, reason: collision with root package name */
    public static cb f176127e;

    /* renamed from: f, reason: collision with root package name */
    public static cb f176128f;

    /* renamed from: g, reason: collision with root package name */
    public static bb f176129g;

    /* renamed from: h, reason: collision with root package name */
    public static bb f176130h;

    public static final HashMap e(ib ibVar, cb cbVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ibVar.getClass();
        HashMap map = new HashMap();
        String str6 = "";
        if (cbVar == null || (str = cbVar.f175926f) == null) {
            str = "";
        }
        map.put("share_report_pre_msg_icon_url", str);
        if (cbVar == null || (str2 = cbVar.f175925e) == null) {
            str2 = "";
        }
        map.put("share_report_pre_msg_desc", str2);
        if (cbVar == null || (str3 = cbVar.f175923c) == null) {
            str3 = "";
        }
        map.put("share_report_pre_msg_title", str3);
        if (cbVar == null || (str4 = cbVar.f175924d) == null) {
            str4 = "";
        }
        map.put("share_report_pre_msg_url", str4);
        if (cbVar != null && (str5 = cbVar.f175927g) != null) {
            str6 = str5;
        }
        map.put("share_report_pre_msg_appid", str6);
        return map;
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean z16 = env.f247396a instanceof Activity;
        gj4.g gVar = env.f247399d;
        if (!z16 || !(gVar instanceof gj4.m)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareCustomContent", "context error!", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, context error", null);
            return false;
        }
        String str = (String) msg.f247333a.get("friend");
        String str2 = (String) msg.f247333a.get("timeline");
        String str3 = (String) msg.f247333a.get("menuItems");
        String str4 = (String) msg.f247333a.get("opItems");
        f176127e = new cb(str);
        f176128f = new cb(str2);
        f176129g = new bb(str3);
        f176130h = new bb(str4);
        cb cbVar = f176127e;
        kotlin.jvm.internal.o.d(cbVar);
        if (!cbVar.f176536b) {
            cb cbVar2 = f176128f;
            kotlin.jvm.internal.o.d(cbVar2);
            if (!cbVar2.f176536b) {
                bb bbVar = f176129g;
                kotlin.jvm.internal.o.d(bbVar);
                if (!bbVar.f176536b) {
                    bb bbVar2 = f176130h;
                    kotlin.jvm.internal.o.d(bbVar2);
                    if (!bbVar2.f176536b) {
                        cb cbVar3 = f176127e;
                        kotlin.jvm.internal.o.d(cbVar3);
                        if (cbVar3.f176535a) {
                            cb cbVar4 = f176127e;
                            kotlin.jvm.internal.o.d(cbVar4);
                            if (!cbVar4.a()) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "shareFriendData isNotAvailable, friendStr = " + str, null);
                                gVar.c(msg.f247558c, msg.f247564i + ":fail, add share item, but friend data lack", null);
                                return false;
                            }
                        }
                        cb cbVar5 = f176127e;
                        kotlin.jvm.internal.o.d(cbVar5);
                        if (cbVar5.f176535a) {
                            cb cbVar6 = f176128f;
                            kotlin.jvm.internal.o.d(cbVar6);
                            if (!cbVar6.a()) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "timelineTLData isNotAvailable, timelineStr = " + str2, null);
                                gVar.c(msg.f247558c, msg.f247564i + ":fail, add timeline item, but timeline data lack", null);
                                return false;
                            }
                        }
                        cb cbVar7 = f176127e;
                        kotlin.jvm.internal.o.d(cbVar7);
                        if (!cbVar7.f176535a) {
                            cb cbVar8 = f176128f;
                            kotlin.jvm.internal.o.d(cbVar8);
                            if (!cbVar8.f176535a) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "have to add either share friend or timeline!", null);
                                gVar.c(msg.f247558c, msg.f247564i + ":fail, have to add either share friend or timeline!", null);
                                return false;
                            }
                        }
                        bb bbVar3 = f176129g;
                        kotlin.jvm.internal.o.d(bbVar3);
                        if (bbVar3.f176535a) {
                            bb bbVar4 = f176129g;
                            kotlin.jvm.internal.o.d(bbVar4);
                            if (!bbVar4.a()) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "menuItemsData isNotAvailable, timelineStr = " + str2, null);
                                gVar.c(msg.f247558c, msg.f247564i + ":fail, add menuItemsData item, but menuItemsData data lack", null);
                                return false;
                            }
                        }
                        bb bbVar5 = f176130h;
                        kotlin.jvm.internal.o.d(bbVar5);
                        if (bbVar5.f176535a) {
                            bb bbVar6 = f176130h;
                            kotlin.jvm.internal.o.d(bbVar6);
                            if (!bbVar6.a()) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "opItemsData isNotAvailable, timelineStr = " + str2, null);
                                gVar.c(msg.f247558c, msg.f247564i + ":fail, add opItemsData item, but opItemsData data lack", null);
                                return false;
                            }
                        }
                        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(env.f247396a, 0, false);
                        i1Var.f198461i = new db(env);
                        i1Var.f198463m = new eb(env);
                        Context context = env.f247396a;
                        WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
                        if (webViewUI == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareCustomContent", "webViewUI == null!", null);
                            gVar.c(msg.f247558c, msg.f247564i + ":fail, webViewUI == null", null);
                            return false;
                        }
                        com.tencent.mm.plugin.webview.core.c3 controller = webViewUI.C1;
                        kotlin.jvm.internal.o.f(controller, "controller");
                        vk4.m0 recentForwardReporter = webViewUI.f173764h2.f173843i;
                        kotlin.jvm.internal.o.f(recentForwardReporter, "recentForwardReporter");
                        fb fbVar = new fb(env);
                        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
                        com.tencent.mm.pluginsdk.forward.m mVar = new com.tencent.mm.pluginsdk.forward.m();
                        i1Var.f198464n = new com.tencent.mm.plugin.webview.ui.tools.widget.p(i1Var, mVar, webViewUI, controller, recentForwardReporter, null);
                        i1Var.f198477u = new com.tencent.mm.plugin.webview.ui.tools.widget.r(mVar, recentForwardReporter, fbVar, controller);
                        i1Var.f198479v = new com.tencent.mm.plugin.webview.ui.tools.widget.s(mVar, i1Var);
                        i1Var.f198469q = new gb(env);
                        i1Var.f198475t = new hb(env);
                        i1Var.u();
                        return true;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "menuItem or opItem, json parse fail", null);
                gVar.c(msg.f247558c, msg.f247564i + ":fail, menuItem or opItem, json parse fail!", null);
                return false;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "share friends or timeline, json parse fail", null);
        gVar.c(msg.f247558c, msg.f247564i + ":fail, share friends or timeline, json parse fail!", null);
        return false;
    }

    @Override // gj4.q2
    public int b() {
        return 368;
    }

    @Override // gj4.q2
    public String c() {
        return "shareCustomContent";
    }
}

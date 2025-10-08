package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.fav.api.DelFavoriteData;
import com.tencent.mm.plugin.fav.api.DoFavoriteData;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.websearch.api.circlesearch.CircleSearchInfo;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jl0;

/* loaded from: classes6.dex */
public final class n4 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n4 f176254d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f176255e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f176256f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f176257g;

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f176258h;

    /* renamed from: i, reason: collision with root package name */
    public static final oh5.g f176259i;

    /* renamed from: m, reason: collision with root package name */
    public static final boolean f176260m;

    /* renamed from: n, reason: collision with root package name */
    public static final boolean f176261n;

    static {
        n4 n4Var = new n4();
        f176254d = n4Var;
        f176255e = je.a.a(n4Var);
        f176256f = 345;
        f176257g = "handleMPPageAction";
        f176258h = true;
        f176259i = oh5.h.a(a4.f175866d);
        f176260m = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_can_share_url_exceprt, false);
        f176261n = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_biz_android_excerpt_share_image, 0) == 1;
    }

    public static final int e(n4 n4Var, int i16, Intent intent) {
        n4Var.getClass();
        int i17 = 0;
        if (i16 == -1) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
            if (!(stringArrayListExtra == null || stringArrayListExtra.isEmpty())) {
                Iterator<T> it = stringArrayListExtra.iterator();
                while (it.hasNext()) {
                    i17 = com.tencent.mm.storage.d3.E4((String) it.next()) ? i17 | 1 : i17 | 2;
                }
            }
        }
        return i17;
    }

    public final boolean A(gj4.j jVar, gj4.y2 y2Var) {
        boolean z16 = jVar.f247396a instanceof WebViewUI;
        gj4.g gVar = jVar.f247399d;
        if (!z16) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return true;
        }
        if (((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).da()) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        } else {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        }
        return true;
    }

    public final boolean B(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) msg.f247333a.get(gl.d4.COL_ID), 0);
        gj4.g gVar = env.f247399d;
        if (iO <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleMPPageAction", "kvStat id can't be 0", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return true;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(iO, (String) msg.f247333a.get("data"));
        gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    public final boolean C(gj4.j jVar, gj4.y2 y2Var) {
        Context context = jVar.f247396a;
        boolean z16 = context instanceof WebViewUI;
        gj4.g gVar = jVar.f247399d;
        if (!z16) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail, is not WebviewUI", null);
            return true;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        vi4.p0 p0Var = (vi4.p0) ((WebViewUI) context).f173777n2.f174072g.f171715h.getValue();
        int i16 = p0Var != null ? p0Var.f382891d : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "handleMPPageAction current trans status  = " + i16 + '}', null);
        HashMap map = new HashMap();
        map.put("status", Integer.valueOf(i16));
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        return true;
    }

    public final boolean D(gj4.j jVar, gj4.y2 y2Var) throws IllegalAccessException, InstantiationException {
        sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
        yb0.m2 m2VarA = jVar.a();
        String strA0 = m2VarA != null ? ((com.tencent.mm.plugin.webview.core.q0) m2VarA).a0() : null;
        gj4.g gVar = jVar.f247399d;
        if (uVar != null && (jVar.f247396a instanceof WebViewUI)) {
            rj1.f0 f0Var = (rj1.f0) uVar;
            if (f0Var.n(strA0)) {
                Context context = jVar.f247396a;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
                String stringExtra = ((WebViewUI) context).getIntent().getStringExtra("srcUsername");
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "openFinderLive userName null)", null);
                    gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
                    return true;
                }
                String strH = f0Var.h(stringExtra);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strH)) {
                    ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).r(com.tencent.mm.sdk.platformtools.a3.f181960a, stringExtra, strH, 16, ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).i(stringExtra), null);
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "openFinderLive exportId null", null);
                gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
                return true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "openFinderLive service pre condition check fail. url:%s", strA0);
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        return true;
    }

    public final boolean E(gj4.j jVar, gj4.y2 y2Var) {
        Object obj = y2Var.f247333a.get("jumpUrl");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        Object obj2 = y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        String str3 = str2 == null ? "" : str2;
        Object obj3 = y2Var.f247333a.get("downloadTitle");
        String str4 = obj3 instanceof String ? (String) obj3 : null;
        String str5 = str4 == null ? "" : str4;
        Object obj4 = y2Var.f247333a.get("confirmLabel");
        String str6 = obj4 instanceof String ? (String) obj4 : null;
        String str7 = str6 == null ? "" : str6;
        Object obj5 = y2Var.f247333a.get("cancelLabel");
        String str8 = obj5 instanceof String ? (String) obj5 : null;
        String str9 = str8 != null ? str8 : "";
        if (wk5.n0.K(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleMPPageAction", "openMPApp: jumpUrl \u4e3a\u7a7a", null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail jumpUrl invalid", null);
            return true;
        }
        yt.q2 q2Var = (yt.q2) bv4.n0.c(yt.q2.class);
        Context context = jVar.f247396a;
        ((xt.i) q2Var).getClass();
        xi1.m mVar = xi1.m.f424009a;
        kotlin.jvm.internal.o.g(context, "context");
        mVar.a(context, str, 2, true, str3, str5, str7, str9);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "openMPApp: jumpUrl=" + str + ", title=" + str3 + ", downloadTitle=" + str5 + ", confirmLabel=" + str7 + ", cancelLabel=" + str9, null);
        return true;
    }

    public final boolean F(gj4.j jVar, gj4.y2 y2Var) throws JSONException {
        String string;
        Object obj = y2Var.f247333a.get("urlList");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                String string2 = jSONArray.getString(i16);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "preloadImage url=" + string2, null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                wu0.f fVar = new wu0.f();
                fVar.f417281b = true;
                fVar.f417280a = false;
                if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                    string = "";
                } else {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(py2.a.d());
                    sb6.append("preview_");
                    char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
                    sb6.append(com.tencent.mm.sdk.platformtools.z2.b(string2.getBytes()));
                    string = sb6.toString();
                }
                fVar.f417285f = string;
                vu0.a.b().i(string2, null, fVar.a(), new b4(jCurrentTimeMillis));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiHandleMPPageAction", e16, "preloadImage parse jsonArray error", new Object[0]);
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean G(gj4.j r8, gj4.y2 r9) {
        /*
            r7 = this;
            java.lang.String r0 = "optString(...)"
            java.util.Map r1 = r9.f247333a
            java.lang.String r2 = "reportData"
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = ""
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L2b
            r3.<init>(r1)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "data"
            java.lang.String r1 = r3.optString(r1, r2)     // Catch: java.lang.Exception -> L2b
            kotlin.jvm.internal.o.f(r1, r0)     // Catch: java.lang.Exception -> L2b
            java.lang.String r4 = "music_data"
            java.lang.String r3 = r3.optString(r4, r2)     // Catch: java.lang.Exception -> L29
            kotlin.jvm.internal.o.f(r3, r0)     // Catch: java.lang.Exception -> L29
            r2 = r3
            goto L3d
        L29:
            r0 = move-exception
            goto L2d
        L2b:
            r0 = move-exception
            r1 = r2
        L2d:
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r3 = "MicroMsg.JsApiHandleMPPageAction"
            java.lang.String r4 = "reportByLeaveForMPGateway, ex = %s"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r4, r0)
        L3d:
            sk4.b r0 = sk4.b.f357052a
            boolean r3 = r0.a()
            r4 = 0
            if (r3 != 0) goto L47
            goto L69
        L47:
            java.lang.String r3 = "reportByLeaveForMPGateway"
            java.lang.String r5 = "MicroMsg.MPVideoPreviewDataMgr"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r4)
            java.util.Map r3 = r9.f247333a
            java.lang.String r6 = "native_data"
            java.lang.Object r3 = r3.get(r6)
            java.lang.String r3 = (java.lang.String) r3
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r6 == 0) goto L66
            java.lang.String r0 = "reportByLeaveForMPGateway native_data null"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r4)
            goto L69
        L66:
            r0.c(r3)
        L69:
            com.tencent.mm.plugin.webview.modeltools.f1.b(r1)
            com.tencent.mm.plugin.webview.modeltools.f1.c(r2)
            gj4.g r8 = r8.f247399d
            java.lang.String r0 = r9.f247558c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r9 = r9.f247564i
            r1.append(r9)
            java.lang.String r9 = ":ok"
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r8.c(r0, r9, r4)
            r8 = 1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.n4.G(gj4.j, gj4.y2):boolean");
    }

    public final boolean H(gj4.j jVar, gj4.y2 y2Var) {
        String str = (String) y2Var.f247333a.get("reportData");
        if (str == null || wk5.n0.K(str)) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return true;
        }
        String PROCESS_MAIN = com.tencent.mm.sdk.platformtools.z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, new IPCString(str), d4.f175934d, null);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        return true;
    }

    public final boolean I(gj4.j jVar, gj4.y2 y2Var) {
        Object obj = y2Var.f247333a.get(MimeTypes.BASE_TYPE_TEXT);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        com.tencent.mm.sdk.platformtools.b0.d(jVar.f247396a, MimeTypes.BASE_TYPE_TEXT, str, null);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        return true;
    }

    public final boolean J(gj4.j jVar, gj4.y2 y2Var) {
        com.tencent.xweb.z0 settings;
        int i16 = com.tencent.mm.sdk.platformtools.x8.y((String) y2Var.f247333a.get("disable"), false) ? Integer.MAX_VALUE : 0;
        MMWebView mMWebView = jVar.f247400e;
        if (mMWebView == null || (settings = mMWebView.getSettings()) == null) {
            return true;
        }
        settings.x(i16);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean K(gj4.j r29, gj4.y2 r30) {
        /*
            Method dump skipped, instructions count: 930
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.n4.K(gj4.j, gj4.y2):boolean");
    }

    public final boolean L(gj4.j jVar, gj4.y2 y2Var) {
        Object obj = y2Var.f247333a.get("buttons");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            jVar.f247399d.c(y2Var.f247558c, "handleMPPageAction:fail params invalid", null);
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                arrayList.add(new Pair(jSONObjectOptJSONObject.optString(gl.d4.COL_ID), jSONObjectOptJSONObject.optString("label")));
            }
            ((rd5.t0) rd5.t0.f344539d).B(new i4(jVar, arrayList, y2Var));
        } catch (Exception unused) {
        }
        return true;
    }

    public final boolean M(gj4.j jVar, gj4.y2 y2Var) {
        bw.m1 m1Var = (bw.m1) bv4.n0.c(bw.m1.class);
        Object obj = ((HashMap) y2Var.f247333a).get(gl.d4.COL_USERNAME);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (!(str2.length() == 0) && kotlin.jvm.internal.o.b("wxid_wi_1d142z0zdj03", str2)) {
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("enter_scene"), 0);
            String strA = com.tencent.mm.ui.n2.a(str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "showChatBotPrivacyPageSheet enterType:" + iO, null);
            ((bw.d0) m1Var).Fa(jVar.f247396a, str2, iO, strA, new j4(jVar, y2Var));
            return true;
        }
        String strConcat = "chatbotUsername is invalid: ".concat(str2);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleMPPageAction", strConcat, null);
        Map mapK = ph5.c1.k(new oh5.l("err_desc", strConcat));
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", mapK);
        return true;
    }

    public final boolean N(gj4.j jVar, gj4.y2 y2Var) {
        Context context = jVar.f247396a;
        boolean z16 = context instanceof WebViewUI;
        gj4.g gVar = jVar.f247399d;
        if (!z16) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return true;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        WebViewUI webViewUI = (WebViewUI) context;
        String str = (String) y2Var.f247333a.get("color");
        String str2 = (String) y2Var.f247333a.get("traceId");
        if (str2 == null) {
            str2 = "";
        }
        float fK = com.tencent.mm.sdk.platformtools.x8.K((String) y2Var.f247333a.get("alpha"), 0.0f);
        if (fK <= 0.0f || fK > 1.0f) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail alpha value is invalid", null);
            return true;
        }
        int top = 0;
        int iC = com.tencent.mm.plugin.webview.ui.tools.z0.c(str, 0);
        View decorView = webViewUI.getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        if ((decorView instanceof ViewGroup) && decorView.findViewById(R.id.piu) == null) {
            View view = new View(webViewUI);
            view.setBackgroundColor(iC);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(fK));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiHandleMPPageAction", "showNavShadow", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiHandleMPPageAction", "showNavShadow", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setId(R.id.piu);
            view.setOnClickListener(new k4(str2, jVar));
            yi1.e eVar = yi1.e.f437041a;
            View view2 = jVar.f247400e;
            if (view2 != null && decorView != view2) {
                while (view2 != decorView) {
                    top += view2.getTop();
                    if (!(view2.getParent() instanceof View)) {
                        break;
                    }
                    Object parent = view2.getParent();
                    kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
                    view2 = (View) parent;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "showNavShadow shadowHeight=" + top, null);
            ((ViewGroup) decorView).addView(view, new FrameLayout.LayoutParams(-1, top));
        }
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        return true;
    }

    public final boolean O(gj4.j jVar, gj4.y2 y2Var) {
        Object obj = y2Var.f247333a.get("show");
        boolean zY = com.tencent.mm.sdk.platformtools.x8.y(obj instanceof String ? (String) obj : null, false);
        Context context = jVar.f247396a;
        WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
        if (webViewUI != null) {
            ue.e.e(new l4(zY, webViewUI, jVar, y2Var));
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleMPPageAction", "wrong ctx", null);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        return false;
    }

    public final boolean P(gj4.j jVar, gj4.y2 y2Var) throws NumberFormatException {
        Object obj = y2Var.f247333a.get("entrance");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "0";
        }
        int i16 = Integer.parseInt(str);
        tb0.p0 p0Var = (tb0.p0) bv4.n0.c(tb0.p0.class);
        Context context = jVar.f247396a;
        nh4.a aVar = CircleSearchInfo.f171451s;
        Map params = y2Var.f247333a;
        kotlin.jvm.internal.o.f(params, "params");
        JSONObject jSONObjectA = yh.l0.a(params);
        kotlin.jvm.internal.o.d(jSONObjectA);
        ((sb0.e) p0Var).da(context, 7, i16, aVar.a(jSONObjectA).b());
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", ph5.q0.f327432d);
        return true;
    }

    public final boolean Q(gj4.j jVar, gj4.y2 y2Var) {
        Context context = jVar.f247396a;
        WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
        if (webViewUI != null) {
            Object obj = y2Var.f247333a.get("show");
            ue.e.e(new m4(com.tencent.mm.sdk.platformtools.x8.y(obj instanceof String ? (String) obj : null, false), webViewUI, jVar, y2Var));
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleMPPageAction", "wrong ctx", null);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", ph5.b1.d(new oh5.l("err_desc", "context is not webviewUI")));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:226:0x08fd  */
    @Override // gj4.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(gj4.j r21, gj4.y2 r22) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.n4.a(gj4.j, gj4.y2):boolean");
    }

    @Override // gj4.q2
    public int b() {
        return f176256f;
    }

    @Override // gj4.q2
    public String c() {
        return f176257g;
    }

    @Override // jj4.a
    public boolean d() {
        return f176258h;
    }

    public final boolean f(gj4.j jVar, gj4.y2 y2Var) {
        if (com.tencent.mm.sdk.platformtools.x8.K0((String) y2Var.f247333a.get("mpUrl"))) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail, mpUrl is null", null);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0((String) y2Var.f247333a.get("bizUsrName"))) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail, bizUsrName is null", null);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0((String) y2Var.f247333a.get("videoUrl"))) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail, videoUrl is null", null);
            return false;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0((String) y2Var.f247333a.get("videoVid"))) {
            return true;
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail, videoVid is null", null);
        return false;
    }

    public final boolean g(gj4.j jVar, gj4.y2 y2Var) {
        String str;
        String str2;
        Object obj = y2Var.f247333a.get("excerptKeys");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) obj;
        Object obj2 = y2Var.f247333a.get("pageKey");
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
        String str4 = (String) obj2;
        String str5 = (String) y2Var.f247333a.get("url");
        String str6 = (String) y2Var.f247333a.get("src_displayname");
        String str7 = (String) y2Var.f247333a.get("itemShowType");
        String str8 = (String) y2Var.f247333a.get("src_username");
        String str9 = (String) y2Var.f247333a.get("userName");
        String strValueOf = String.valueOf(str5);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            yb0.m2 m2VarA = jVar.a();
            if (m2VarA == null || (str2 = ((com.tencent.mm.plugin.webview.core.q0) m2VarA).f171928y) == null) {
                Object obj3 = y2Var.f247333a.get("key_webview_init_url");
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                str2 = (String) obj3;
            }
            str = str2;
        } else {
            str = strValueOf;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            int iH = h(str3, str4, str, str6, str7, str8, str9);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "[delFavoriteExcerpt] main process result = " + iH, null);
            x(jVar, y2Var, iH, -1L);
            return true;
        }
        DelFavoriteData delFavoriteData = new DelFavoriteData();
        delFavoriteData.f94678d = str3;
        delFavoriteData.f94679e = str4;
        delFavoriteData.f94680f = str;
        if (str6 == null) {
            str6 = "";
        }
        delFavoriteData.f94681g = str6;
        if (str7 == null) {
            str7 = "";
        }
        delFavoriteData.f94682h = str7;
        if (str8 == null) {
            str8 = "";
        }
        delFavoriteData.f94683i = str8;
        if (str9 == null) {
            str9 = "";
        }
        delFavoriteData.f94684m = str9;
        IPCInteger iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.extension.l.b(com.tencent.mm.sdk.platformtools.z9.f182649a, delFavoriteData, d3.class);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "[delFavoriteExcerpt] tools process result = " + iPCInteger.f64404d, null);
        x(jVar, y2Var, iPCInteger.f64404d, -1L);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int h(java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.n4.h(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):int");
    }

    public final boolean i(gj4.j jVar, gj4.y2 y2Var) throws NumberFormatException {
        Object obj = y2Var.f247333a.get("msgId");
        String str = obj instanceof String ? (String) obj : null;
        String str2 = str == null ? "0" : str;
        int iO0 = com.tencent.mm.sdk.platformtools.x8.o0(str2, 0);
        if (iO0 == 0) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail invalid msgId", null);
            return true;
        }
        Object obj2 = y2Var.f247333a.get("idx");
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        int iO = com.tencent.mm.sdk.platformtools.x8.O(str3 != null ? str3 : "0", 0);
        Object obj3 = y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String str4 = obj3 instanceof String ? (String) obj3 : null;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = str4;
        Object obj4 = y2Var.f247333a.get("showSuccessToast");
        String str6 = obj4 instanceof String ? (String) obj4 : null;
        if (str6 == null) {
            str6 = "false";
        }
        ((rd5.t0) rd5.t0.f344539d).B(new u3(jVar, str5, iO0, iO, y2Var, str2, com.tencent.mm.sdk.platformtools.x8.y(str6, false)));
        return true;
    }

    public final boolean j(gj4.y2 y2Var) {
        Object obj = y2Var.f247333a.get("appMsgId");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "appMsgId: ".concat(str), null);
            com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCString(str), e3.class, v3.f176444d);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "try deleteBrandOutbox, but appMsgId isInvalid: " + y2Var.f247333a.get("appMsgId"), null);
        return false;
    }

    public final boolean k(gj4.j jVar, gj4.y2 y2Var) {
        Context context = jVar.f247396a;
        boolean z16 = context instanceof WebViewUI;
        gj4.g gVar = jVar.f247399d;
        if (!z16) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return true;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        WebViewUI webViewUI = (WebViewUI) context;
        Object obj = y2Var.f247333a.get("disable");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            com.tencent.mm.plugin.webview.ui.tools.a6 a6Var = webViewUI.f173764h2;
            if (a6Var != null) {
                a6Var.f173850p = zBooleanValue ? com.tencent.mm.plugin.webview.ui.tools.f7.DISABLED : com.tencent.mm.plugin.webview.ui.tools.f7.ENABLED;
            }
        }
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        return true;
    }

    public final boolean l(gj4.j jVar, gj4.y2 y2Var) {
        Object obj = y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = y2Var.f247333a.get("excerptList");
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj2;
        Object obj3 = y2Var.f247333a.get("cover");
        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) obj3;
        Object obj4 = y2Var.f247333a.get("key_webview_init_url");
        kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.String");
        String str4 = (String) obj4;
        Object obj5 = y2Var.f247333a.get("pageKey");
        kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.String");
        String str5 = (String) obj5;
        String str6 = (String) y2Var.f247333a.get("src_displayname");
        String str7 = (String) y2Var.f247333a.get("itemShowType");
        String str8 = (String) y2Var.f247333a.get("src_username");
        String str9 = (String) y2Var.f247333a.get("userName");
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            int iM = m(str, str2, str3, str4, str5, str6, str7, str8, str9);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "[doFavoriteExcerpt] main process result = " + iM, null);
            x(jVar, y2Var, iM, -1L);
            return true;
        }
        DoFavoriteData doFavoriteData = new DoFavoriteData();
        doFavoriteData.f94685d = str;
        doFavoriteData.f94686e = str2;
        doFavoriteData.f94687f = str3;
        doFavoriteData.f94688g = str4;
        doFavoriteData.f94689h = str5;
        if (str6 == null) {
            str6 = "";
        }
        doFavoriteData.f94690i = str6;
        if (str7 == null) {
            str7 = "";
        }
        doFavoriteData.f94691m = str7;
        if (str8 == null) {
            str8 = "";
        }
        doFavoriteData.f94692n = str8;
        if (str9 == null) {
            str9 = "";
        }
        doFavoriteData.f94693o = str9;
        Bundle bundle = (Bundle) com.tencent.mm.ipcinvoker.extension.l.b(com.tencent.mm.sdk.platformtools.z9.f182649a, doFavoriteData, f3.class);
        if (bundle == null) {
            return true;
        }
        int i16 = bundle.getInt("key_result_code", 2);
        long j16 = bundle.getLong("key_result_id", -1L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "[doFavoriteExcerpt] tools process result code = " + i16 + ", favId = " + j16, null);
        x(jVar, y2Var, i16, j16);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.n4.m(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):int");
    }

    public final boolean n(String str, String str2, String str3, String str4, String str5, LinkedList linkedList, String str6, String str7, int i16) {
        if (rn0.f.f(i16)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleMPPageAction", "[favoriteUrl] itemShowType isBizVideo = " + i16, null);
            return false;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212570n = true;
        com.tencent.mm.plugin.webview.model.z zVar = new com.tencent.mm.plugin.webview.model.z();
        zVar.f173156h = true;
        zVar.f173152d = str4;
        zVar.f173150b = str2;
        zVar.f173151c = str3;
        zVar.f173153e = "";
        zVar.f173154f = str5;
        zVar.f173155g = linkedList;
        zVar.f173149a = str;
        jl0 jl0Var = new jl0();
        zVar.f173158j = jl0Var;
        jl0Var.f402503d = i16;
        jl0Var.f402510n = str7;
        jl0Var.f402511o = String.valueOf(str6);
        com.tencent.mm.plugin.webview.model.a0.a(doFavoriteEvent, zVar);
        d4Var.f212573q = false;
        doFavoriteEvent.e();
        if (doFavoriteEvent.f51438h.f212683a == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "[favoriteUrl] do favorite success", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleMPPageAction", "[favoriteUrl] do favorite fail", null);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x017f  */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.tencent.mmkv.MMKV, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final rn0.g1 o(gj4.j r26, gj4.y2 r27) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.n4.o(gj4.j, gj4.y2):rn0.g1");
    }

    public final boolean p(gj4.j jVar, gj4.y2 y2Var) {
        boolean z16 = jVar.f247396a instanceof WebViewUI;
        gj4.g gVar = jVar.f247399d;
        if (!z16) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return true;
        }
        HashMap map = new HashMap();
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        kotlin.jvm.internal.o.d(strF);
        map.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, strF);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "getClientLanguage lan: ".concat(strF), null);
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        return true;
    }

    public final boolean q(gj4.j jVar, gj4.y2 y2Var) {
        boolean z16 = jVar.f247396a instanceof WebViewUI;
        gj4.g gVar = jVar.f247399d;
        if (!z16) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return true;
        }
        HashMap map = new HashMap();
        String strC = com.tencent.mm.sdk.platformtools.k2.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
        kotlin.jvm.internal.o.f(strC, "getActualTranslateLanguageIso(...)");
        map.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, strC);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "getClientTranslateLanguage lan: ".concat(strC), null);
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        return true;
    }

    public final boolean r(gj4.j jVar, gj4.y2 y2Var) {
        Object obj = y2Var.f247333a.get("type");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "0";
        }
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1(str, 0);
        if (iD1 != 0) {
            Object obj2 = y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null) {
                str2 = "";
            }
            ((gk1.r) ((rl.m) bv4.n0.c(rl.m.class))).ma(iD1, str2, new x3(jVar, y2Var));
            return true;
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail draftType error", null);
        return true;
    }

    public final boolean s(gj4.j jVar, gj4.y2 y2Var) {
        vk4.k0 k0Var;
        vk4.k0 k0Var2;
        boolean z16 = jVar.f247396a instanceof WebViewUI;
        gj4.g gVar = jVar.f247399d;
        if (!z16) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return true;
        }
        HashMap map = new HashMap();
        yb0.m2 m2VarA = jVar.a();
        com.tencent.mm.plugin.webview.core.q0 q0Var = m2VarA instanceof com.tencent.mm.plugin.webview.core.q0 ? (com.tencent.mm.plugin.webview.core.q0) m2VarA : null;
        long j16 = 0;
        map.put("clickTimeMs", Long.valueOf((q0Var == null || (k0Var2 = q0Var.U) == null) ? 0L : k0Var2.f384033s));
        yb0.m2 m2VarA2 = jVar.a();
        com.tencent.mm.plugin.webview.core.q0 q0Var2 = m2VarA2 instanceof com.tencent.mm.plugin.webview.core.q0 ? (com.tencent.mm.plugin.webview.core.q0) m2VarA2 : null;
        if (q0Var2 != null && (k0Var = q0Var2.U) != null) {
            j16 = k0Var.f384036v;
        }
        map.put("enterTimeMs", Long.valueOf(j16));
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        return true;
    }

    public final String t(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        try {
            String host = Uri.parse(str).getHost();
            return host == null ? "unknow" : host;
        } catch (Exception unused) {
            return "unknow";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean u(gj4.j r7, gj4.y2 r8) {
        /*
            r6 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            yb0.m2 r1 = r7.a()
            r2 = 0
            if (r1 == 0) goto L13
            com.tencent.mm.plugin.webview.core.q0 r1 = (com.tencent.mm.plugin.webview.core.q0) r1
            java.lang.String r1 = r1.a0()
            goto L14
        L13:
            r1 = r2
        L14:
            java.lang.Class<sj1.u> r3 = sj1.u.class
            wg0.a r3 = rg0.j1.s(r3)
            sj1.u r3 = (sj1.u) r3
            java.lang.String r4 = "MicroMsg.JsApiHandleMPPageAction"
            if (r3 == 0) goto L67
            android.content.Context r5 = r7.f247396a
            boolean r5 = r5 instanceof com.tencent.mm.plugin.webview.ui.tools.WebViewUI
            if (r5 == 0) goto L67
            rj1.f0 r3 = (rj1.f0) r3
            boolean r5 = r3.n(r1)
            if (r5 != 0) goto L2f
            goto L67
        L2f:
            android.content.Context r1 = r7.f247396a
            java.lang.String r5 = "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI"
            kotlin.jvm.internal.o.e(r1, r5)
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r1 = (com.tencent.mm.plugin.webview.ui.tools.WebViewUI) r1
            android.content.Intent r1 = r1.getIntent()
            java.lang.String r5 = "srcUsername"
            java.lang.String r1 = r1.getStringExtra(r5)
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r5 == 0) goto L50
            java.lang.String r1 = "doGetLiveStatus userName null)"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r2)
            goto L71
        L50:
            java.lang.String r3 = r3.h(r1)
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 == 0) goto L60
            java.lang.String r1 = "doGetLiveStatus exportId null"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r2)
            goto L71
        L60:
            com.tencent.mm.pluginsdk.model.z r3 = com.tencent.mm.pluginsdk.model.z.f179182a
            boolean r1 = r3.m(r1)
            goto L72
        L67:
            java.lang.String r3 = "openFinderLive service pre condition check fail. url:%s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r1)
        L71:
            r1 = 0
        L72:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r3 = "liveStatus"
            r0.put(r3, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "getLiveStatus status:"
            r1.<init>(r5)
            java.lang.Object r3 = r0.get(r3)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r2)
            java.lang.String r1 = r8.f247558c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r8 = r8.f247564i
            r2.append(r8)
            java.lang.String r8 = ":ok"
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            gj4.g r7 = r7.f247399d
            r7.c(r1, r8, r0)
            r7 = 1
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.newjsapi.n4.u(gj4.j, gj4.y2):boolean");
    }

    public final boolean v(gj4.j jVar, gj4.y2 y2Var) {
        MMWebView mMWebView;
        Activity activityA = mt4.a.a(jVar.f247396a);
        gj4.g gVar = jVar.f247399d;
        if (activityA == null) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return true;
        }
        int iC = nk.c(activityA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "handleMPPageAction navBarHeight=" + iC, null);
        HashMap map = new HashMap();
        float f16 = (float) iC;
        Context context = jVar.f247396a;
        float f17 = (!(context instanceof WebViewUI) || (mMWebView = ((WebViewUI) context).f173760g) == null) ? js4.e.f() : mMWebView.getMMDensity();
        map.put("height", Float.valueOf(f16 / f17));
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        return true;
    }

    public final boolean w(gj4.j jVar, gj4.y2 y2Var) {
        vj.w6 w6Var = (vj.w6) rg0.j1.s(vj.w6.class);
        boolean z16 = false;
        boolean zIsTeenMode = w6Var != null ? w6Var.isTeenMode() : false;
        if (!zIsTeenMode) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiHandleMPPageAction", "getTeenModeTemporaryVisitInfo isTeenMode = " + zIsTeenMode, null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail, not int teen mode now", null);
            return true;
        }
        HashMap map = new HashMap();
        yb0.m2 m2VarA = jVar.a();
        String strA0 = m2VarA != null ? ((com.tencent.mm.plugin.webview.core.q0) m2VarA).a0() : null;
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
        if ((uVar != null && ((rj1.f0) uVar).n(strA0)) || (m2VarA != null && ((com.tencent.mm.plugin.webview.core.q0) m2VarA).f171904m)) {
            z16 = true;
        }
        c0Var.f292771d = z16;
        map.put("isValidVisitNoAccessPage", Boolean.valueOf(z16));
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCVoid(), g3.class, new y3(map, c0Var, jVar, y2Var));
        return true;
    }

    public final void x(gj4.j jVar, gj4.y2 y2Var, int i16, long j16) {
        if (i16 == 1) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        }
        if (i16 == 2) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        }
        if (i16 == 3) {
            z3 z3Var = new z3(jVar, y2Var);
            String strR = is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.c_d);
            vz1.b4 b4Var = (vz1.b4) bv4.n0.c(vz1.b4.class);
            Context context = jVar.f247396a;
            kotlin.jvm.internal.o.d(strR);
            ((com.tencent.mm.plugin.fav.ui.z9) b4Var).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            if (context instanceof Activity) {
                com.tencent.mm.ui.widget.snackbar.j.b(strR, is4.a.r(context, R.string.c_a), (Activity) context, com.tencent.mm.sdk.platformtools.a3.q() ? com.tencent.mm.plugin.fav.ui.x9.f95917a : new com.tencent.mm.plugin.fav.ui.y9(j16, context), z3Var);
            }
        }
    }

    public final boolean y(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) msg.f247333a.get(gl.d4.COL_ID), 0L);
        long jU2 = com.tencent.mm.sdk.platformtools.x8.U((String) msg.f247333a.get("key"), 0L);
        long jU3 = com.tencent.mm.sdk.platformtools.x8.U((String) msg.f247333a.get("value"), 0L);
        gj4.g gVar = env.f247399d;
        if (jU <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleMPPageAction", "idKey id can't be 0", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
            return true;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(jU, jU2, jU3);
        gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    public final boolean z(gj4.j jVar, gj4.y2 y2Var) {
        Object obj = y2Var.f247333a.get("entrance");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "0";
        }
        boolean zMa = ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ma(7, Integer.parseInt(str));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "isEnabledForCircleToSearch status:" + zMa, null);
        if (zMa) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", ph5.b1.d(new oh5.l("supportExtInfo", Boolean.TRUE)));
            return true;
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", ph5.b1.d(new oh5.l("err_desc", "circleToSearch is not enabled.")));
        return true;
    }
}

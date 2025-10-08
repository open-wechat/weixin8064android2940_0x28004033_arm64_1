package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import gj4.y2;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.st2;

/* loaded from: classes6.dex */
public abstract class u {
    public static final void a(int i16, st2 st2Var) {
        WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper = new WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper();
        webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper.f176794d = st2Var;
        if (i16 == 1) {
            String PROCESS_MAIN = z9.f182649a;
            kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
            com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper, new d(), n.f176799d);
        } else {
            if (i16 != 2) {
                return;
            }
            String PROCESS_MAIN2 = z9.f182649a;
            kotlin.jvm.internal.o.f(PROCESS_MAIN2, "PROCESS_MAIN");
            com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN2, webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper, new c(), m.f176798d);
        }
    }

    public static final void b(ze.f invokeContext, st2 finderVideoInfoForMp) {
        JSONObject jSONObjectOptJSONObject;
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        kotlin.jvm.internal.o.g(finderVideoInfoForMp, "finderVideoInfoForMp");
        StringBuilder sb6 = new StringBuilder("enterFinderFullScreen localFeedId: ");
        sb6.append(finderVideoInfoForMp.getString(20));
        sb6.append(", extInfo: ");
        JSONObject jSONObjectA = invokeContext.a();
        String string = null;
        sb6.append(jSONObjectA != null ? jSONObjectA.optJSONObject("extInfo") : null);
        m2.j("MicroMsg.WebViewVideoFinderActionHandler", sb6.toString(), null);
        WebViewVideoFinderActionHandler$EnterFinderFullScreenInfo webViewVideoFinderActionHandler$EnterFinderFullScreenInfo = new WebViewVideoFinderActionHandler$EnterFinderFullScreenInfo();
        webViewVideoFinderActionHandler$EnterFinderFullScreenInfo.f176792d = finderVideoInfoForMp;
        JSONObject jSONObjectA2 = invokeContext.a();
        if (jSONObjectA2 != null && (jSONObjectOptJSONObject = jSONObjectA2.optJSONObject("extInfo")) != null) {
            string = jSONObjectOptJSONObject.toString();
        }
        if (string == null) {
            string = "";
        }
        webViewVideoFinderActionHandler$EnterFinderFullScreenInfo.f176793e = string;
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, webViewVideoFinderActionHandler$EnterFinderFullScreenInfo, new f(), new o(invokeContext));
    }

    public static final void c(String localFeedId, di5.l callback) {
        kotlin.jvm.internal.o.g(localFeedId, "localFeedId");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.WebViewVideoFinderActionHandler", "getFinderVideoInfo localFeedId: ".concat(localFeedId), null);
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, new IPCString(localFeedId), new j(), new r(localFeedId, callback));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void d(String action, gj4.j env, y2 msg) throws JSONException {
        String str;
        String str2;
        String string;
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.WebViewVideoFinderActionHandler", "handlerFinderAction action: ".concat(action), null);
        str = "";
        switch (action.hashCode()) {
            case -1741233496:
                if (action.equals("getFinderFeedInfo")) {
                    Object obj = msg.f247333a.get("localFeedId");
                    str2 = obj instanceof String ? (String) obj : null;
                    str = str2 != null ? str2 : "";
                    m2.j("MicroMsg.WebViewVideoFinderActionHandler", "getFinderFeedInfo localFeedId: %s", str);
                    String PROCESS_MAIN = z9.f182649a;
                    kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
                    com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, new IPCString(str), new h(), new p(env, msg, str));
                    break;
                }
                break;
            case -327096186:
                if (action.equals("getSearchFinderPlayInfo")) {
                    Object obj2 = msg.f247333a.get("data");
                    if (obj2 != null && (string = obj2.toString()) != null) {
                        str = string;
                    }
                    m2.j("MicroMsg.WebViewVideoFinderActionHandler", "getFinderPlayInfo data: %s", str);
                    String PROCESS_MAIN2 = z9.f182649a;
                    kotlin.jvm.internal.o.f(PROCESS_MAIN2, "PROCESS_MAIN");
                    com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN2, new IPCString(str), new k(), new s(env, msg));
                    break;
                }
                break;
            case 295901137:
                if (action.equals("operateFinderVideo")) {
                    Object obj3 = msg.f247333a.get("data");
                    String str3 = obj3 instanceof String ? (String) obj3 : null;
                    str = str3 != null ? str3 : "";
                    m2.j("MicroMsg.WebViewVideoFinderActionHandler", "operateFinderVideo data: ".concat(str), null);
                    if (!(str.length() == 0)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("data", str);
                        if (msg.f247333a.containsKey("isLike")) {
                            Object obj4 = msg.f247333a.get("isLike");
                            String str4 = obj4 instanceof String ? (String) obj4 : null;
                            jSONObject.put("isLike", str4 != null ? Boolean.parseBoolean(str4) : false);
                        }
                        if (msg.f247333a.containsKey("isFav")) {
                            Object obj5 = msg.f247333a.get("isFav");
                            String str5 = obj5 instanceof String ? (String) obj5 : null;
                            jSONObject.put("isFav", str5 != null ? Boolean.parseBoolean(str5) : false);
                        }
                        m2.j("MicroMsg.WebViewVideoFinderActionHandler", "operateFinderVideo operateData: " + jSONObject, null);
                        String PROCESS_MAIN3 = z9.f182649a;
                        kotlin.jvm.internal.o.f(PROCESS_MAIN3, "PROCESS_MAIN");
                        com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN3, new IPCString(jSONObject.toString()), new l(), new t(env, msg));
                        break;
                    } else {
                        env.f247399d.c(msg.f247558c, msg.f247564i + ":fail", null);
                        break;
                    }
                }
                break;
            case 329436478:
                if (action.equals("getFinderPlayInfo")) {
                    Object obj6 = msg.f247333a.get("data");
                    str2 = obj6 instanceof String ? (String) obj6 : null;
                    str = str2 != null ? str2 : "";
                    m2.j("MicroMsg.WebViewVideoFinderActionHandler", "getFinderPlayInfo data: %s", str);
                    String PROCESS_MAIN4 = z9.f182649a;
                    kotlin.jvm.internal.o.f(PROCESS_MAIN4, "PROCESS_MAIN");
                    com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN4, new IPCString(str), new i(), new q(env, msg));
                    break;
                }
                break;
        }
    }
}

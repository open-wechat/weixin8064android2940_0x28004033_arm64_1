package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.plugin.appbrand.jsapi.pay.o1;
import com.tencent.mm.plugin.lite.s;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import dl.si;
import gj4.y2;
import i40.g0;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class l extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l f176495d = new l();

    /* renamed from: e, reason: collision with root package name */
    public static gj4.j f176496e;

    /* renamed from: f, reason: collision with root package name */
    public static y2 f176497f;

    /* renamed from: g, reason: collision with root package name */
    public static final IListener f176498g;

    static {
        final b0 b0Var = b0.f50648d;
        f176498g = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay.JsApiRequestMerchantTransfer$liteAppCloseWindowEvent$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                gj4.g gVar;
                LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                o.g(event, "event");
                si siVar = event.f51815g;
                if (siVar.f214096a != 3 || !x8.D0(siVar.f214098c, "wxalite735b0917c7aabe235747cbfbe75cb71b@pay")) {
                    return false;
                }
                m2.j("MicroMsg.JsApiRequestMerchantTransfer", "close liteapp appId %s, %s", siVar.f214098c, "wxalite735b0917c7aabe235747cbfbe75cb71b@pay");
                gj4.j jVar = l.f176496e;
                if (jVar != null && (gVar = jVar.f247399d) != null) {
                    y2 y2Var = l.f176497f;
                    String str = y2Var != null ? y2Var.f247558c : null;
                    StringBuilder sb6 = new StringBuilder();
                    y2 y2Var2 = l.f176497f;
                    sb6.append(y2Var2 != null ? y2Var2.f247564i : null);
                    sb6.append(":fail");
                    gVar.c(str, sb6.toString(), null);
                }
                dead();
                return false;
            }
        };
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        String strA0;
        o.g(env, "env");
        o.g(msg, "msg");
        f176496e = env;
        f176497f = msg;
        m2.j("MicroMsg.JsApiRequestMerchantTransfer", "JsApiRequestMerchantTransfer data:" + msg.f247333a, null);
        yb0.m2 m2VarA = env.a();
        if (m2VarA == null || (strA0 = ((q0) m2VarA).a0()) == null) {
            MMWebView mMWebView = env.f247400e;
            String url = mMWebView != null ? mMWebView.getUrl() : null;
            strA0 = url == null ? "" : url;
        }
        yb0.m2 m2VarA2 = env.a();
        String strW = m2VarA2 != null ? ((c3) m2VarA2).W(strA0) : "";
        Map params = msg.f247333a;
        o.f(params, "params");
        params.put("sourceType", "WEBVIEW");
        Map params2 = msg.f247333a;
        o.f(params2, "params");
        params2.put("sourceAppId", strW);
        String string = new JSONObject(msg.f247333a).toString();
        o.f(string, "toString(...)");
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalite735b0917c7aabe235747cbfbe75cb71b@pay");
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        bundle.putString("query", string);
        bundle.putLong("timeout", 30000L);
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
        bundle.putBoolean("withDownloadLoading", true);
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = LiteAppOpenScene.WEBVIEW;
        liteAppReferrerInfo.sceneId = strW;
        bundle.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
        s sVar = new s();
        sVar.f135536d = new j(env, msg);
        ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Zd(a3.f181960a, bundle, true, false, sVar, new k(env, msg));
        f176498g.alive();
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return o1.NAME;
    }
}

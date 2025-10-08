package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.plugin.appbrand.jsapi.pay.m1;
import com.tencent.mm.plugin.lite.s;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import gj4.y2;
import i40.g0;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h f176490d = new h();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        String strA0;
        o.g(env, "env");
        o.g(msg, "msg");
        m2.j("MicroMsg.JsApiRequestMedicalInsurancePay", "JsApiRequestMedicalInsurancePay data:" + msg.f247333a, null);
        yb0.m2 m2VarA = env.a();
        if (m2VarA == null || (strA0 = ((q0) m2VarA).a0()) == null) {
            MMWebView mMWebView = env.f247400e;
            String url = mMWebView != null ? mMWebView.getUrl() : null;
            strA0 = url == null ? "" : url;
        }
        yb0.m2 m2VarA2 = env.a();
        String strW = m2VarA2 != null ? ((c3) m2VarA2).W(strA0) : "";
        String string = new JSONObject(msg.f247333a).toString();
        o.f(string, "toString(...)");
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalitebd687f90a5690a0e4fe5b08bfb273e90@pay");
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        bundle.putString("query", string);
        bundle.putLong("timeout", 30000L);
        bundle.putBoolean("withDownloadLoading", true);
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = LiteAppOpenScene.WEBVIEW;
        liteAppReferrerInfo.sceneId = strW;
        bundle.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
        s sVar = new s();
        sVar.f135536d = new f(env, msg);
        ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Zd(a3.f181960a, bundle, true, false, sVar, new g(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 494;
    }

    @Override // gj4.q2
    public String c() {
        return m1.NAME;
    }
}

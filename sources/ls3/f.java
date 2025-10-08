package ls3;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.ui.tools.widget.MMWebViewWithJsApi;
import com.tencent.mm.plugin.webview.ui.tools.widget.x1;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import gj4.m;
import gl.d4;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.p;
import pw3.x0;
import qs3.l;
import vi4.v0;
import vj.l9;
import yb0.b3;
import yb0.r2;

/* loaded from: classes4.dex */
public final class f implements x1 {

    /* renamed from: a, reason: collision with root package name */
    public final MMWebView f300276a;

    /* renamed from: b, reason: collision with root package name */
    public final a f300277b;

    /* renamed from: c, reason: collision with root package name */
    public final l f300278c;

    /* renamed from: d, reason: collision with root package name */
    public r2 f300279d;

    public f(MMWebView webView, a formData, l lVar) {
        Object objM311constructorimpl;
        o.g(webView, "webView");
        o.g(formData, "formData");
        this.f300276a = webView;
        this.f300277b = formData;
        this.f300278c = lVar;
        SnsMethodCalculate.markStartTimeMs("onInit", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        try {
            Result.Companion companion = Result.INSTANCE;
            f();
            webView.setTag(R.id.r8r, this);
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            p.c("SnsAd.FormView", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        SnsMethodCalculate.markEndTimeMs("onInit", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public void a(MMWebView mMWebView, String str) throws JSONException {
        a aVar = this.f300277b;
        SnsMethodCalculate.markStartTimeMs("onPageStarted", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        try {
            m2.j("SnsAd.FormView", "onPageStarted, url is " + str, null);
            JSONObject jSONObject = new JSONObject();
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            jSONObject.put(d4.COL_ID, aVar.f300256a);
            jSONObject.put("componentId", aVar.a());
            if (str == null) {
                str = "";
            }
            jSONObject.put("url", str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("event", "onWebViewLoadStart");
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            linkedHashMap.put("params", string);
            aVar.c(linkedHashMap);
        } catch (JSONException e16) {
            m2.e("SnsAd.FormView", "form view page started exception: " + e16.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onPageStarted", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public boolean b(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("closeWindow", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        SnsMethodCalculate.markEndTimeMs("closeWindow", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public boolean c(String str) {
        SnsMethodCalculate.markStartTimeMs("handleUrlLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        SnsMethodCalculate.markEndTimeMs("handleUrlLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w1
    public boolean callback(int i16, Bundle bundle) {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        m2.j("SnsAd.FormView", "the action code is " + i16, null);
        f();
        if (this.f300279d == null) {
            m2.e("SnsAd.FormView", "the jsApi handler is null, can't call!!!", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
            return false;
        }
        if (bundle == null) {
            m2.e("SnsAd.FormView", "the data is null, please check it!!", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
            return false;
        }
        if (i16 == 151) {
            try {
                e(bundle);
            } catch (Throwable th6) {
                m2.e("SnsAd.FormView", "do jump url exception: " + th6.getMessage(), null);
            }
        } else if (i16 == 152) {
            a aVar = this.f300277b;
            SnsMethodCalculate.markStartTimeMs("doAdH5Fun", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
            String strK = c2.k(bundle, "callbackId");
            String str = strK == null ? "" : strK;
            String strK2 = c2.k(bundle, "sns_landing_pages_h5_params");
            if (strK2 == null) {
                strK2 = "";
            }
            if (str.length() == 0) {
                m2.e("SnsAd.FormView", "the callback id is empty!!!!", null);
                SnsMethodCalculate.markEndTimeMs("doAdH5Fun", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
            } else {
                r2 r2Var = this.f300279d;
                if (r2Var == null) {
                    m2.e("SnsAd.FormView", "the jsApiCallback is null", null);
                    SnsMethodCalculate.markEndTimeMs("doAdH5Fun", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
                } else {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        JSONObject jSONObject = new JSONObject(strK2);
                        aVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("getQrExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
                        SnsMethodCalculate.markEndTimeMs("getQrExtInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
                        jSONObject.put("qrExtInfo", aVar.f300260e);
                        String strOptString = jSONObject.optString("funcName", "");
                        e eVar = e.f300274a;
                        d dVar = new d(r2Var, str, this.f300278c, aVar.b(), this.f300276a.getContext(), this.f300277b);
                        o.d(strOptString);
                        eVar.a(dVar, strOptString, jSONObject);
                        objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
                    } catch (Throwable th7) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th7));
                    }
                    if (Result.m317isFailureimpl(objM311constructorimpl)) {
                        p.c("SnsAd.FormView", Result.m314exceptionOrNullimpl(objM311constructorimpl));
                    }
                    Result.m317isFailureimpl(objM311constructorimpl);
                    SnsMethodCalculate.markEndTimeMs("doAdH5Fun", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public void d(MMWebView mMWebView, String str) throws JSONException {
        a aVar = this.f300277b;
        SnsMethodCalculate.markStartTimeMs("onPageFinished", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        try {
            m2.j("SnsAd.FormView", "onPageFinished, url is " + str, null);
            JSONObject jSONObject = new JSONObject();
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormData");
            jSONObject.put(d4.COL_ID, aVar.f300256a);
            jSONObject.put("componentId", aVar.a());
            if (str == null) {
                str = "";
            }
            jSONObject.put("url", str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("event", "onWebViewLoadFinish");
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            linkedHashMap.put("params", string);
            aVar.c(linkedHashMap);
        } catch (JSONException e16) {
            m2.e("SnsAd.FormView", "form view page started exception: " + e16.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onPageFinished", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
    }

    public final void e(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("doJumpUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        String strK = c2.k(bundle, "sns_landing_pages_ad_jumpurl");
        if (strK == null) {
            strK = "";
        }
        l lVar = this.f300278c;
        String strM = lVar != null ? lVar.m() : null;
        if (strM == null) {
            strM = "";
        }
        String strConcat = "traceid=".concat(strM);
        String strC = lVar != null ? lVar.c() : null;
        if (strC == null) {
            strC = "";
        }
        String strB = ka.b(strK, strConcat, "aid=".concat(strC));
        o.f(strB, "appendUri(...)");
        String strA = lVar != null ? fs3.h.a(lVar) : "";
        String strB2 = x0.b(strB, strA);
        o.f(strB2, "appendAdUxInfo(...)");
        Intent intent = new Intent();
        x0.c(intent, strA);
        intent.putExtra("rawUrl", strB2);
        intent.putExtra("useJs", true);
        intent.putExtra("type", 4294967041L);
        x0.a(intent, 84);
        oq4.l.j(this.f300276a.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        SnsMethodCalculate.markEndTimeMs("doJumpUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("ensureJsApiHandler", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
        if (this.f300279d == null) {
            m jsapi = null;
            if (((b3) n0.c(b3.class)) != null) {
                MMWebView mMWebView = this.f300276a;
                ((v0) ((l9) n0.c(l9.class))).getClass();
                try {
                    if (mMWebView instanceof MMWebViewWithJsApi) {
                        jsapi = ((MMWebViewWithJsApi) mMWebView).getJsapi();
                    }
                } catch (Throwable unused) {
                }
            }
            this.f300279d = jsapi;
        }
        SnsMethodCalculate.markEndTimeMs("ensureJsApiHandler", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormViewController");
    }
}

package com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid;

import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ra1.d;
import rd5.t0;
import ta1.g;
import wk5.c;
import wk5.i0;
import xa1.v;
import xa1.w;
import xa1.y;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b$\u0010%J$\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\nH\u0007R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/openmaterial/ui/hybrid/OpenMaterialJsBridge;", "", "", "htmlTemplateContent", "Lta1/g;", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", "Lcom/tencent/mm/plugin/appbrand/openmaterial/model/AppBrandOpenMaterialDetailModel;", "openMaterialDetailModels", "attachMyOpenMaterials2Template", "", "launchJsonStr", "Loh5/f0;", "launchWeApp", "", "newHeight", "onWindowHeightChange", "weAppJsonStr", "onWeAppExposure", "Lcom/tencent/mm/ui/widget/MMWebView;", "webView", "Lcom/tencent/mm/ui/widget/MMWebView;", "Lxa1/v;", "launchWeAppDelegate", "Lxa1/v;", "getLaunchWeAppDelegate", "()Lxa1/v;", "setLaunchWeAppDelegate", "(Lxa1/v;)V", "Lxa1/w;", "weAppExposureDelegate", "Lxa1/w;", "getWeAppExposureDelegate", "()Lxa1/w;", "setWeAppExposureDelegate", "(Lxa1/w;)V", "<init>", "(Lcom/tencent/mm/ui/widget/MMWebView;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class OpenMaterialJsBridge {
    private v launchWeAppDelegate;
    private w weAppExposureDelegate;
    private final MMWebView webView;

    public OpenMaterialJsBridge(MMWebView webView) {
        o.g(webView, "webView");
        this.webView = webView;
    }

    public final byte[] attachMyOpenMaterials2Template(byte[] htmlTemplateContent, g gVar, List<? extends AppBrandOpenMaterialDetailModel> openMaterialDetailModels) throws JSONException {
        o.g(htmlTemplateContent, "htmlTemplateContent");
        o.g(gVar, "scene");
        o.g(openMaterialDetailModels, "openMaterialDetailModels");
        StringBuilder sb6 = new StringBuilder("attachMyOpenMaterials2Template, scene: ");
        String myName = gVar.f362821d;
        sb6.append(myName);
        m2.j("MicroMsg.AppBrand.OpenMaterialJsBridge", sb6.toString(), null);
        JSONArray jSONArray = new JSONArray();
        for (AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel : openMaterialDetailModels) {
            JSONObject jSONObject = new JSONObject();
            try {
                AppBrandOpenMaterialModel appBrandOpenMaterialModel = appBrandOpenMaterialDetailModel.f81213d;
                AppBrandOpenMaterialModel appBrandOpenMaterialModel2 = appBrandOpenMaterialDetailModel.f81213d;
                jSONObject.put("appId", appBrandOpenMaterialModel.f81220d);
                jSONObject.put("versionType", appBrandOpenMaterialModel2.f81221e);
                jSONObject.put("enterPath", appBrandOpenMaterialModel2.f81222f);
                jSONObject.put("iconUrl", appBrandOpenMaterialModel2.f81223g);
                jSONObject.put("functionName", appBrandOpenMaterialModel2.f81224h);
                jSONObject.put("functionDesc", appBrandOpenMaterialDetailModel.f81216g);
                JSONArray jSONArray2 = new JSONArray();
                List categories = appBrandOpenMaterialDetailModel.f81214e;
                o.f(categories, "categories");
                Iterator it = categories.iterator();
                while (it.hasNext()) {
                    jSONArray2.put((String) it.next());
                }
                jSONObject.put("functionCategories", jSONArray2);
                jSONObject.put(b.SCORE, Float.valueOf(appBrandOpenMaterialDetailModel.f81215f));
                jSONArray.put(jSONObject);
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.OpenMaterialJsBridge", "attachMyOpenMaterials2Template, " + appBrandOpenMaterialDetailModel + " to json fail since " + e16, null);
            }
        }
        String string = jSONArray.toString();
        o.f(string, "toString(...)");
        Charset charset = c.f393260a;
        String str = new String(htmlTemplateContent, charset);
        o.f(myName, "myName");
        byte[] bytes = i0.r(i0.r(str, "###scene###", myName, false), "###preloadObjFeedsData###", string, false).getBytes(charset);
        o.f(bytes, "getBytes(...)");
        return bytes;
    }

    public final v getLaunchWeAppDelegate() {
        return this.launchWeAppDelegate;
    }

    public final w getWeAppExposureDelegate() {
        return this.weAppExposureDelegate;
    }

    @JavascriptInterface
    public final void launchWeApp(String launchJsonStr) throws JSONException {
        o.g(launchJsonStr, "launchJsonStr");
        m2.j("MicroMsg.AppBrand.OpenMaterialJsBridge", "launchWeApp, launchJsonStr: ".concat(launchJsonStr), null);
        v vVar = this.launchWeAppDelegate;
        if (vVar == null) {
            m2.s("MicroMsg.AppBrand.OpenMaterialJsBridge", "launchWeApp, launchWeAppDelegateSnapshot is null", null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(launchJsonStr);
            String string = jSONObject.getString("appId");
            int i16 = jSONObject.getInt("versionType");
            String string2 = jSONObject.getString("enterPath");
            o.d(string);
            o.d(string2);
            ra1.c cVar = (ra1.c) vVar;
            ((t0) t0.f344539d).B(new ra1.b(cVar.f343722a, cVar.f343723b, string, i16, string2));
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.OpenMaterialJsBridge", "launchWeApp, fail since " + e16, null);
        }
    }

    @JavascriptInterface
    public final void onWeAppExposure(String weAppJsonStr) throws JSONException {
        o.g(weAppJsonStr, "weAppJsonStr");
        m2.j("MicroMsg.AppBrand.OpenMaterialJsBridge", "onWeAppExposure, weAppJsonStr: ".concat(weAppJsonStr), null);
        w wVar = this.weAppExposureDelegate;
        if (wVar == null) {
            m2.s("MicroMsg.AppBrand.OpenMaterialJsBridge", "onWeAppExposure, weAppExposureDelegateSnapshot is null", null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(weAppJsonStr);
            String string = jSONObject.getString("appId");
            int i16 = jSONObject.getInt("versionType");
            String string2 = jSONObject.getString("enterPath");
            o.d(string);
            o.d(string2);
            ((d) wVar).a(string, i16, string2);
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.OpenMaterialJsBridge", "onWeAppExposure, fail since " + e16, null);
        }
    }

    public final void onWindowHeightChange(int i16) {
        m2.j("MicroMsg.AppBrand.OpenMaterialJsBridge", "onWindowHeightChange, newHeight: " + i16, null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("height", i16);
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            ((t0) t0.f344539d).B(new y(string, this));
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.OpenMaterialJsBridge", "onWindowHeightChange, fail since " + e16, null);
        }
    }

    public final void setLaunchWeAppDelegate(v vVar) {
        this.launchWeAppDelegate = vVar;
    }

    public final void setWeAppExposureDelegate(w wVar) {
        this.weAppExposureDelegate = wVar;
    }
}

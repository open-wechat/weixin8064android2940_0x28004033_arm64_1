package com.tencent.mm.plugin.magicbrush;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import com.tencent.mm.plugin.appbrand.jsapi.se;
import java.util.HashSet;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002BI\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\rj\b\u0012\u0004\u0012\u00020\u0005`\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/MBAppBrandAdaptor;", "Lj23/j;", "Lcom/tencent/mm/plugin/appbrand/jsapi/l;", "Landroid/content/Context;", "context", "", "instanceName", "Lcom/tencent/mm/plugin/appbrand/jsruntime/t;", "jsRuntime", "Lcom/tencent/mm/appbrand/commonjni/AppBrandJsBridgeBinding;", "jsBridge", "Lj23/t;", "pkgManagement", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "jsapiNameSet", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/jsruntime/t;Lcom/tencent/mm/appbrand/commonjni/AppBrandJsBridgeBinding;Lj23/t;Ljava/util/HashSet;)V", "mb-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MBAppBrandAdaptor implements j23.j, com.tencent.mm.plugin.appbrand.jsapi.l {

    /* renamed from: d, reason: collision with root package name */
    public final Context f139119d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsruntime.t f139120e;

    /* renamed from: f, reason: collision with root package name */
    public final AppBrandJsBridgeBinding f139121f;

    /* renamed from: g, reason: collision with root package name */
    public final j23.t f139122g;

    /* renamed from: h, reason: collision with root package name */
    public final String f139123h;

    /* renamed from: i, reason: collision with root package name */
    public final Handler f139124i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f139125m;

    /* renamed from: n, reason: collision with root package name */
    public final String f139126n;

    public MBAppBrandAdaptor(Context context, String instanceName, com.tencent.mm.plugin.appbrand.jsruntime.t jsRuntime, AppBrandJsBridgeBinding jsBridge, j23.t pkgManagement, HashSet<String> jsapiNameSet) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
        kotlin.jvm.internal.o.g(jsBridge, "jsBridge");
        kotlin.jvm.internal.o.g(pkgManagement, "pkgManagement");
        kotlin.jvm.internal.o.g(jsapiNameSet, "jsapiNameSet");
        this.f139119d = context;
        this.f139120e = jsRuntime;
        this.f139121f = jsBridge;
        this.f139122g = pkgManagement;
        this.f139123h = wk5.n0.o0(instanceName, "_", instanceName);
        this.f139124i = new Handler(Looper.getMainLooper());
        this.f139125m = oh5.h.a(new l4(this, jsapiNameSet));
        this.f139126n = "MBAppBrandAdaptor_".concat(instanceName);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public uc.b B(Class cls) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void a(int i16, String str) throws JSONException {
        if (str != null) {
            String str2 = this.f139126n;
            try {
                JSONObject jSONObject = new JSONObject(str);
                Object objOpt = jSONObject.opt("errCode");
                if (objOpt != null) {
                    jSONObject.put("_errCode", objOpt);
                    com.tencent.mm.sdk.platformtools.m2.s(str2, "jsapi result has errCode ?? " + objOpt, null);
                }
                Object objOpt2 = jSONObject.opt("errno");
                String strOptString = jSONObject.optString("errMsg", "");
                if (objOpt2 != null) {
                    jSONObject.put("errCode", objOpt2);
                } else {
                    kotlin.jvm.internal.o.d(strOptString);
                    if (wk5.n0.y(strOptString, ":ok", false)) {
                        jSONObject.put("errCode", 0);
                    } else {
                        jSONObject.put("errCode", -3);
                    }
                }
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                str = string;
            } catch (JSONException unused) {
                com.tencent.mm.sdk.platformtools.m2.e(str2, "json format failed: ".concat(str), null);
            }
        } else {
            str = null;
        }
        this.f139121f.invokeCallbackHandler(i16, str, se.b(null));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsapi.f0 b(Class cls) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean c(String api, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        kotlin.jvm.internal.o.g(api, "api");
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void d(String event, String data, int[] dst) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(dst, "dst");
        e(event, data, hashCode());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void e(String event, String data, int i16) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        b43.g0.f11874a.getClass();
        this.f139121f.subscribeHandler(event, data, i16, "{\"nativeTime\": " + System.currentTimeMillis() + '}');
    }

    public String f(String api, String data, String extData, int i16) {
        kotlin.jvm.internal.o.g(api, "api");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(extData, "extData");
        Object obj = (com.tencent.mm.plugin.appbrand.jsapi.j0) ((Map) ((oh5.n) this.f139125m).getValue()).get(api);
        AppBrandJsBridgeBinding appBrandJsBridgeBinding = this.f139121f;
        String str = this.f139126n;
        if (obj == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "jsapi " + api + " not found!", null);
            appBrandJsBridgeBinding.invokeCallbackHandler(i16, "{\"errMsg\":\"Not found\", \"errCode\": -2}", se.b(null));
            return "";
        }
        if (obj instanceof com.tencent.mm.plugin.appbrand.jsapi.z0) {
            appBrandJsBridgeBinding.invokeCallbackHandler(i16, ((com.tencent.mm.plugin.appbrand.jsapi.z0) obj).z(this, new JSONObject(data)), se.b(null));
            return "";
        }
        if (obj instanceof com.tencent.mm.plugin.appbrand.jsapi.g) {
            ((com.tencent.mm.plugin.appbrand.jsapi.g) obj).i(new oe(this.f139120e, this, new JSONObject(data), extData.length() > 0 ? new JSONObject(extData) : null, i16));
            return "";
        }
        if (obj instanceof com.tencent.mm.plugin.appbrand.jsapi.f) {
            ((com.tencent.mm.plugin.appbrand.jsapi.f) obj).A(this, new JSONObject(data), i16);
            return "";
        }
        com.tencent.mm.sdk.platformtools.m2.e(str, "why you use jsapi " + api + " without test???", null);
        return "";
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void g(String event, String data) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        e(event, data, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public String getAppId() {
        return this.f139122g.g();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public r11.b getAppState() {
        return r11.b.FOREGROUND;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public int getComponentId() {
        return hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getContext, reason: from getter */
    public Context getF139119d() {
        return this.f139119d;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public wd1.g2 getDialogContainer() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.appstorage.t1 getFileSystem() {
        return this.f139122g.b();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsapi.k getInterceptor() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getJsRuntime, reason: from getter */
    public com.tencent.mm.plugin.appbrand.jsruntime.t getF139120e() {
        return this.f139120e;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean isRunning() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void j(com.tencent.mm.plugin.appbrand.jsapi.m5 event, int[] dst) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(dst, "dst");
        String strK = event.k();
        kotlin.jvm.internal.o.f(strK, "getName(...)");
        String strO = event.o();
        kotlin.jvm.internal.o.f(strO, "getData(...)");
        d(strK, strO, dst);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void k(Runnable runnable, long j16) {
        kotlin.jvm.internal.o.g(runnable, "runnable");
        this.f139124i.postDelayed(runnable, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsapi.g0 m(Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean o(com.tencent.mm.plugin.appbrand.jsapi.g0 g0Var) {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void p(Runnable runnable) {
        kotlin.jvm.internal.o.g(runnable, "runnable");
        this.f139124i.post(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsapi.j0 t(String apiName) {
        kotlin.jvm.internal.o.g(apiName, "apiName");
        return (com.tencent.mm.plugin.appbrand.jsapi.j0) ((Map) ((oh5.n) this.f139125m).getValue()).get(apiName);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void w(com.tencent.mm.plugin.appbrand.jsapi.m5 event) {
        kotlin.jvm.internal.o.g(event, "event");
        event.p(this).m();
    }
}

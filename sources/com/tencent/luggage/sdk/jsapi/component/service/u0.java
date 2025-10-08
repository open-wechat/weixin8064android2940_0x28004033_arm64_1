package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.o5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u0 {

    /* renamed from: b, reason: collision with root package name */
    public static final t0 f29053b = new t0(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f29054a;

    public u0(String moduleName) {
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        this.f29054a = moduleName;
    }

    public final void a(t8 service) throws JSONException {
        String str = this.f29054a;
        kotlin.jvm.internal.o.g(service, "service");
        try {
            JSONObject jSONObject = new JSONObject();
            AppBrandRuntime runtime = service.getRuntime();
            if (runtime != null) {
                if (((o5) runtime.b(o5.class)).a()) {
                    jSONObject.put("isLazyLoad", true);
                }
                if ((runtime instanceof ge.n) && ((ge.n) runtime).S1()) {
                    jSONObject.put("exportBaseMethods", true);
                }
            }
            jSONObject.put("moduleName", str);
            f29053b.a(service, str, jSONObject);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.d(string);
            m2.j("Luggage.FULL.EventOnSubPackageReady", "dispatch appId(" + service.getAppId() + ") onSubPackageReady(" + string + ')', null);
            service.e("onSubPackageReady", string, 0);
        } catch (JSONException unused) {
            m2.e("Luggage.FULL.EventOnSubPackageReady", "dispatch with service(" + service.getAppId() + "), create data failed", null);
        }
    }
}

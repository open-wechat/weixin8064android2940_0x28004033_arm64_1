package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Build;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class d0 extends m implements c0 {

    /* renamed from: v */
    public final /* synthetic */ e0 f76012v = new e0();

    /* renamed from: w */
    public final String f76013w = "AppBrandComponentWxaSharedKT";

    /* renamed from: x */
    public Boolean f76014x;

    public void W(JSONObject config) {
        kotlin.jvm.internal.o.g(config, "config");
        X(config);
        b0(config, "system", "Android " + Build.VERSION.RELEASE);
        b0(config, "systemApiLevel", Integer.valueOf(Build.VERSION.SDK_INT));
        b0(config, "brand", Build.BRAND);
        b0(config, "pixelRatio", Float.valueOf(((com.tencent.mm.plugin.appbrand.y) this).getF139119d().getResources().getDisplayMetrics().density));
    }

    public void X(JSONObject provideConfig) throws JSONException {
        kotlin.jvm.internal.o.g(provideConfig, "provideConfig");
        kf kfVar = lf.f76703a;
        kfVar.a(provideConfig, "platform", Platform.ANDROID);
        kfVar.a(provideConfig, "brand", Build.BRAND);
        kfVar.a(provideConfig, "model", vn.w0.m());
    }

    public boolean Y() {
        boolean zBooleanValue;
        if (this.f76014x == null) {
            com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) this;
            ICommLibReader iCommLibReaderZ = yVar.z();
            String str = this.f76013w;
            if (iCommLibReaderZ == null) {
                com.tencent.mm.sdk.platformtools.m2.s(str, "isCollectInvokeCost false, libReader is null", null);
                zBooleanValue = false;
            } else {
                ICommLibReader iCommLibReaderZ2 = yVar.z();
                kotlin.jvm.internal.o.d(iCommLibReaderZ2);
                this.f76014x = Boolean.valueOf(Boolean.parseBoolean(iCommLibReaderZ2.Uc("collectInvokeCost")));
                com.tencent.mm.sdk.platformtools.m2.j(str, "this:" + this + " isCollectInvokeCost:" + this.f76014x, null);
                Boolean bool = this.f76014x;
                kotlin.jvm.internal.o.d(bool);
                zBooleanValue = bool.booleanValue();
            }
        } else {
            Boolean bool2 = this.f76014x;
            kotlin.jvm.internal.o.d(bool2);
            zBooleanValue = bool2.booleanValue();
        }
        if (!zBooleanValue) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f76013w, "this:" + this + " invokeCostManager:" + this.f76752p + " start", null);
        re reVar = this.f76752p;
        kotlin.jvm.internal.o.d(reVar);
        synchronized (reVar) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.JsInvokeCostManager", reVar + " start", null);
            reVar.f77985b = false;
        }
        return true;
    }

    public abstract boolean Z();

    public abstract boolean a0();

    public final void b0(JSONObject obj, String key, Object obj2) {
        kotlin.jvm.internal.o.g(obj, "obj");
        kotlin.jvm.internal.o.g(key, "key");
        try {
            obj.put(key, obj2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f76013w, e16, "put with key(" + key + ')', new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final void k(Runnable runnable, long j16) {
        oh5.f0 f0Var;
        if (runnable == null) {
            return;
        }
        AppBrandRuntime runtime = getRuntime();
        if (runtime != null) {
            runtime.h1(runnable, j16);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            if (Z() || a0()) {
                com.tencent.mm.sdk.platformtools.x3.i(runnable, j16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final void p(Runnable runnable) {
        oh5.f0 f0Var;
        if (runnable == null) {
            return;
        }
        AppBrandRuntime runtime = getRuntime();
        if (runtime != null) {
            runtime.g1(runnable);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            if (Z() || a0()) {
                com.tencent.mm.sdk.platformtools.x3.h(runnable);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void u(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        AppBrandRuntime runtime = getRuntime();
        if (runtime == null) {
            ((rd5.t0) rd5.t0.f344539d).g(runnable);
        } else {
            runtime.f1(runnable);
        }
    }
}

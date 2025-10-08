package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h0 extends b {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f28949g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(z zVar, com.tencent.mm.plugin.appbrand.jsapi.m mVar) {
        super(mVar);
        this.f28949g = zVar;
    }

    @Override // ek.a
    public void a() {
        z zVar = this.f28949g;
        if (zVar.F() == null) {
            m2.e("Luggage.BaseAppBrandServiceLogic", "hy: component released when resumeLoopTasks", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0VarH = z.H(zVar);
        if (f0VarH == null) {
            m2.e("Luggage.BaseAppBrandServiceLogic", "hy: js thread handler not installed", null);
        } else {
            f0VarH.a();
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.b
    public com.tencent.mm.plugin.appbrand.jsruntime.t b(int i16) {
        return this.f28949g.T(i16);
    }

    @Override // ek.a
    public boolean d() {
        z zVar = this.f28949g;
        if (zVar.F() == null) {
            m2.e("Luggage.BaseAppBrandServiceLogic", "hy: component released when doInnerLoopTask", null);
            return true;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0VarH = z.H(zVar);
        if (f0VarH != null) {
            return f0VarH.d();
        }
        m2.e("Luggage.BaseAppBrandServiceLogic", "hy: js thread handler not installed", null);
        return true;
    }

    @Override // ek.a
    public String g(int i16, long j16, long j17, long j18) throws JSONException, IOException {
        this.f28949g.j0(i16, j16, j17, j18);
        WeakReference weakReference = this.f28895d;
        if (weakReference.get() == null) {
            m2.e("MicroMsg.AbsAppBrandDelegate", "hy: component released when getWorkerBaseScripts", null);
            return "";
        }
        String strE = zc1.h.e("wxa_library/android.js");
        String strE2 = zc1.h.e("wxa_library/lazy_load.js");
        JSONObject config = ((t8) weakReference.get()).k0();
        kotlin.jvm.internal.o.g(config, "config");
        try {
            config.put("workerContentType", "app");
        } catch (Exception e16) {
            m2.n("MicroMsg.WASnapshotConfigProvider", e16, "put with key(workerContentType)", new Object[0]);
        }
        try {
            config.put("useWebWorker", true);
            config.put("nativeBufferEnabled", true);
        } catch (JSONException e17) {
            m2.n("MicroMsg.AbsAppBrandDelegate", e17, "put with key useWebWorker)", new Object[0]);
        }
        return String.format("%s;%s;%s;var __wxConfig = %s;", "(function (global) {\n   global.WeixinJSCore = {};\n   global.workerInvokeJsApi = ()=>{};\n})(this)", strE, strE2, config);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.b, ek.a
    public boolean j(String str, String str2) {
        JSONObject jSONObject;
        z zVar = this.f28949g;
        m2.j("Luggage.BaseAppBrandServiceLogic", "syncInitModule appId:%s, module:%s, params:%s", zVar.M(), str, str2);
        if (x8.K0(str2)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(str2);
            } catch (JSONException e16) {
                m2.n("Luggage.BaseAppBrandServiceLogic", e16, "hy: param is not in json format", new Object[0]);
            }
        }
        return zVar.b0(str, jSONObject);
    }

    @Override // ek.a
    public void o(int i16) {
        this.f28949g.k0(i16);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.b, ek.a
    public void z(int i16, String str) {
        this.f28949g.f0(i16, str);
    }
}

package com.tencent.mm.plugin.appbrand.service;

import android.os.SystemClock;
import android.text.TextUtils;
import com.eclipsesource.mmv8.V8ScriptEvaluateRequest;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.appcache.jb;
import com.tencent.mm.plugin.appbrand.appcache.p7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/service/AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Landroid/os/Parcelable;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/appbrand/service/AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class g<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final g f83501d = new g();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest appBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest = (AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest) obj;
        final String str = appBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest.f83446d;
        try {
            p7.c(true);
            ICommLibReader iCommLibReaderB = p7.b();
            f fVar = new f(rVar);
            com.tencent.mm.plugin.appbrand.jsruntime.t tVar = (com.tencent.mm.plugin.appbrand.jsruntime.t) new e(iCommLibReaderB).invoke();
            final d dVar = new d(fVar, tVar);
            com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
            final String[] strArr = appBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest.f83448f;
            if (l0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsValidationInjectorWC", "batchCompileAndGenCodeCache for appId:%s, scripts:%s, v8 addon not found", str, Arrays.toString(strArr));
                return;
            }
            boolean z16 = x8.f182599a;
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList(strArr.length);
            jb jbVar = new jb(new com.tencent.mm.plugin.appbrand.utils.f3(str, appBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest.f83447e), null);
            jbVar.j();
            for (String str2 : strArr) {
                if (!TextUtils.isEmpty(str2)) {
                    com.tencent.mm.plugin.appbrand.appcache.x3 x3VarOpenReadPartialInfo = jbVar.openReadPartialInfo(str2);
                    if (x3VarOpenReadPartialInfo == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsValidationInjectorWC", "batchCompileAndGenCodeCache for appId(%s) path(%s) not found", str, str2);
                    } else {
                        V8ScriptEvaluateRequest v8ScriptEvaluateRequestD = com.tencent.mm.plugin.appbrand.utils.e3.d(str2, x3VarOpenReadPartialInfo, "https://usr/" + com.tencent.mm.plugin.appbrand.appstorage.k1.i(str2));
                        v8ScriptEvaluateRequestD.cacheType = 0;
                        arrayList.add(v8ScriptEvaluateRequestD);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                dVar.run();
            } else {
                l0Var.c0(arrayList, com.tencent.mm.plugin.appbrand.utils.e3.a(), new Runnable() { // from class: com.tencent.mm.plugin.appbrand.utils.e3$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        String string = Arrays.toString(strArr);
                        boolean z17 = x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsValidationInjectorWC", "batchCompileAndGenCodeCache for appId:%s, scripts:%s, cost %dms", str, string, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                        Runnable runnable = dVar;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                });
            }
        } catch (RuntimeException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandLaunchPreCompileAndGenCodeCacheLogic", e16, "invokePreCompileAndGenCodeCacheInAppBrandProcess", new Object[0]);
            if (rVar != null) {
                rVar.a(IPCVoid.f64407d);
            }
        }
    }
}

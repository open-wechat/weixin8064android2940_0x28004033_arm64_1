package com.tencent.mm.plugin.appbrand.launching;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import wq4.u20;

/* loaded from: classes8.dex */
public final class h6 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ h6 f79769a = new h6();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f79770b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final zc1.a0 f79771c = new zc1.a0();

    /* renamed from: d, reason: collision with root package name */
    public static final zc1.a0 f79772d = new zc1.a0();

    /* renamed from: e, reason: collision with root package name */
    public static final zc1.a0 f79773e = new zc1.a0();

    /* renamed from: f, reason: collision with root package name */
    public static final Set f79774f = Collections.newSetFromMap(new ConcurrentHashMap());

    public static z5 a(h6 h6Var, m6 request, di5.l onSuccess, di5.p onError, di5.l lVar, y6 y6Var, u20 cgiCommRequestSource, j6 j6Var, i6 i6Var, Executor executor, String str, int i16, Object obj) {
        q4 q4Var;
        q4 q4Var2;
        di5.l onProgress = (i16 & 8) != 0 ? d6.f79676d : lVar;
        y6 cgiExecutor = (i16 & 16) != 0 ? v5.f80390a : y6Var;
        j6 j6Var2 = (i16 & 64) != 0 ? null : j6Var;
        i6 i6Var2 = (i16 & 128) != 0 ? null : i6Var;
        Executor executor2 = (i16 & 256) != 0 ? null : executor;
        String str2 = (i16 & 512) != 0 ? null : str;
        h6Var.getClass();
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.o.g(onError, "onError");
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(cgiExecutor, "cgiExecutor");
        kotlin.jvm.internal.o.g(cgiCommRequestSource, "cgiCommRequestSource");
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        g6 g6Var = new g6(request, onSuccess, onError, onProgress, cgiExecutor, cgiCommRequestSource, i6Var2, str2, c0Var);
        Map map = f79770b;
        if (map instanceof ConcurrentHashMap) {
            Object objComputeIfAbsent = ((ConcurrentHashMap) map).computeIfAbsent(request, new e6(g6Var));
            kotlin.jvm.internal.o.f(objComputeIfAbsent, "computeIfAbsent(...)");
            q4Var2 = (q4) objComputeIfAbsent;
        } else {
            synchronized (map) {
                q4Var = (q4) ((ConcurrentHashMap) map).get(request);
                if (q4Var == null) {
                    Object objInvoke = g6Var.invoke();
                    ((ConcurrentHashMap) map).put(request, (q4) objInvoke);
                    q4Var = (q4) objInvoke;
                }
            }
            q4Var2 = q4Var;
        }
        if (j6Var2 != null) {
            q4Var2.f80198l.add(j6Var2);
            q4Var2.f80202p = true;
        }
        if (c0Var.f292771d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ICommonPkgFetcher", "waitForPkg enqueue request(" + request + ')', null);
            if (executor2 == null) {
                executor2 = a6.f79613d;
            }
            executor2.execute(new com.tencent.mm.plugin.appbrand.utils.m(new f6(q4Var2), (String) ((oh5.n) request.f79907n).getValue()));
            return z5.f80569e;
        }
        com.tencent.mm.plugin.appbrand.app.h9.aa().getClass();
        com.tencent.mm.plugin.appbrand.app.h9.Ra();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ICommonPkgFetcher", "waitForPkg already executing, add pending callbacks, request(" + request + ')', null);
        f79771c.d(request, onSuccess);
        f79772d.d(request, onError);
        f79773e.d(request, onProgress);
        return z5.f80568d;
    }
}

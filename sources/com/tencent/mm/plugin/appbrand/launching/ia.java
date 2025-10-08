package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class ia implements da1.q, ga {

    /* renamed from: b */
    public final AppBrandRuntime f79800b;

    /* renamed from: c */
    public final String f79801c;

    /* renamed from: d */
    public final String f79802d;

    /* renamed from: e */
    public da1.o f79803e;

    /* renamed from: f */
    public final oh5.g f79804f;

    public ia(AppBrandRuntime rt5, String moduleName, String transactionKey) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        kotlin.jvm.internal.o.g(transactionKey, "transactionKey");
        this.f79800b = rt5;
        this.f79801c = moduleName;
        this.f79802d = transactionKey;
        this.f79804f = oh5.h.a(new ha(this));
    }

    @Override // da1.q
    public void a(da1.o oVar) {
        this.f79803e = oVar;
    }

    @Override // da1.q
    public void b(Executor executor) {
        aa aaVar;
        kotlin.jvm.internal.o.b(executor, da1.n.f209398a);
        Map map = aa.f79621d;
        String transactionKey = this.f79802d;
        kotlin.jvm.internal.o.g(transactionKey, "transactionKey");
        Map map2 = aa.f79621d;
        if (map2 instanceof ConcurrentHashMap) {
            Object objComputeIfAbsent = ((ConcurrentHashMap) map2).computeIfAbsent(transactionKey, new q9(transactionKey));
            kotlin.jvm.internal.o.d(objComputeIfAbsent);
            aaVar = (aa) objComputeIfAbsent;
        } else {
            synchronized (map2) {
                aa aaVar2 = (aa) ((ConcurrentHashMap) map2).get(transactionKey);
                if (aaVar2 == null) {
                    aaVar2 = new aa(transactionKey);
                    ((ConcurrentHashMap) map2).put(transactionKey, aaVar2);
                }
                aaVar = aaVar2;
            }
        }
        AppBrandRuntime appBrandRuntime = aaVar.f79624c;
        AppBrandRuntime appBrandRuntime2 = this.f79800b;
        if (appBrandRuntime == null) {
            aaVar.f79624c = appBrandRuntime2;
        } else {
            kotlin.jvm.internal.o.b(appBrandRuntime, appBrandRuntime2);
        }
        aaVar.f79623b.add(this);
    }
}

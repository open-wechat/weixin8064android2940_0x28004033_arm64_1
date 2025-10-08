package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class o7 implements a9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k6 f81200a;

    public o7(k6 k6Var) {
        this.f81200a = k6Var;
    }

    public void a(n9 n9Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "WorkerContainer had installed. watchAdWorkerCreate", null);
        c cVar = this.f81200a.f79171s2;
        cVar.getClass();
        synchronized (n9Var.f81076g) {
            ve1.b bVar = n9Var.f81075f;
            if (bVar.f381223b != null) {
                cVar.e(bVar);
            }
            n9Var.f81076g.add(cVar);
        }
        this.f81200a.f79171s2.f72601i = new n7(this);
    }
}

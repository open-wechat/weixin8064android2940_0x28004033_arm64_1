package com.tencent.mm.plugin.appbrand.headless;

/* loaded from: classes8.dex */
public final class g implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f73869a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.task.j f73870b;

    public g(p pVar, com.tencent.mm.plugin.appbrand.task.j jVar) {
        this.f73869a = pVar;
        this.f73870b = jVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.headless.p
    public void a(int i16, String str) {
        p pVar = this.f73869a;
        if (pVar != null) {
            pVar.a(i16, str);
        }
        com.tencent.mm.plugin.appbrand.task.j jVar = this.f73870b;
        if (jVar == null) {
            return;
        }
        jVar.f83868m = false;
    }

    @Override // com.tencent.mm.plugin.appbrand.headless.p
    public void onSuccess(String processName) {
        kotlin.jvm.internal.o.g(processName, "processName");
        p pVar = this.f73869a;
        if (pVar != null) {
            pVar.onSuccess(processName);
        }
        com.tencent.mm.plugin.appbrand.task.j jVar = this.f73870b;
        if (jVar == null) {
            return;
        }
        jVar.f83868m = false;
    }
}

package com.tencent.mm.plugin.appbrand.task;

/* loaded from: classes8.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ je.c f83984d;

    /* renamed from: e */
    public final /* synthetic */ w f83985e;

    public u(w wVar, je.c cVar) {
        this.f83985e = wVar;
        this.f83984d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f83985e;
        q.i(wVar.f83996d, wVar.f83997e, wVar.f83998f);
        this.f83984d.a();
    }
}

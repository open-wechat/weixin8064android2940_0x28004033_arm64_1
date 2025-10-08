package com.tencent.mm.plugin.notification.base;

import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f143603d;

    public a(c cVar) {
        this.f143603d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        g0 g0Var = g0.INSTANCE;
        c cVar = this.f143603d;
        g0Var.c(11425, Integer.valueOf(cVar.f143605a.l()), 3, 0, 0);
        cVar.f143605a.a();
        j jVar = cVar.f143605a;
        jVar.f143614a.b();
        jVar.s();
        jVar.f143615b.e(jVar.f(jVar.f143614a.b()));
        jVar.f143614a.b();
        cVar.f143605a.t();
    }
}

package com.tencent.mm.plugin.notification.base;

import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f143604d;

    public b(c cVar) {
        this.f143604d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        g0 g0Var = g0.INSTANCE;
        c cVar = this.f143604d;
        g0Var.c(11425, Integer.valueOf(cVar.f143605a.l()), 2, 0, 0);
        cVar.f143605a.a();
        cVar.f143605a.m();
        cVar.f143605a.w();
        cVar.f143605a.f143615b.a();
    }
}

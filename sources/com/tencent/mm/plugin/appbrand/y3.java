package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class y3 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f86901a;

    public y3(h3 h3Var) {
        this.f86901a = h3Var;
    }

    @Override // e65.f
    public void a(Object obj) {
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = (com.tencent.mm.plugin.appbrand.page.h7) obj;
        h3 h3Var = this.f86901a;
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(h7Var != null);
        h3Var.h("pageView onTerminate loaded[%b], countdown", objArr);
        this.f86901a.f73822g = h7Var;
        this.f86901a.j();
    }
}

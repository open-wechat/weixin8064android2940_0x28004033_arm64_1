package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes8.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.p5 f86287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f86288e;

    public n1(com.tencent.mm.plugin.appbrand.page.p5 p5Var, s4 s4Var) {
        this.f86287d = p5Var;
        this.f86288e = s4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q1.f86372f.put(this.f86287d, this.f86288e);
    }
}

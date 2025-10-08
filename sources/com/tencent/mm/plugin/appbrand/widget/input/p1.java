package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes8.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.p5 f86351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f86352e;

    public p1(com.tencent.mm.plugin.appbrand.page.p5 p5Var, s4 s4Var) {
        this.f86351d = p5Var;
        this.f86352e = s4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q1.h(this.f86351d, this.f86352e);
    }
}

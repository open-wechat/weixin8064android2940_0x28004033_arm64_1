package com.tencent.mm.plugin.appbrand.debugger;

/* loaded from: classes8.dex */
public class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f73351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f73352e;

    public j2(l2 l2Var, String str) {
        this.f73352e = l2Var;
        this.f73351d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        l2.a(this.f73352e, this.f73351d);
    }
}

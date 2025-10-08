package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class w3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f82089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g3 f82090e;

    public w3(g3 g3Var, boolean z16) {
        this.f82090e = g3Var;
        this.f82089d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f82090e.Q(this.f82089d);
    }
}

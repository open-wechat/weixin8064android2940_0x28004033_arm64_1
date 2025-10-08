package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class n4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81813d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g3 f81814e;

    public n4(g3 g3Var, String str) {
        this.f81814e = g3Var;
        this.f81813d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f81814e.x(1, this.f81813d, null, null);
    }
}

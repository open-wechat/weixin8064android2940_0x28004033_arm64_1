package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes8.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f70832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f70833e;

    public m0(l0 l0Var, Class cls) {
        this.f70833e = l0Var;
        this.f70832d = cls;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f70833e.a(this.f70832d, p0.NO_ACTIVITIES_LEFT);
    }
}

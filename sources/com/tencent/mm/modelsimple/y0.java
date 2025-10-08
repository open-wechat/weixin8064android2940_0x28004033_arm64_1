package com.tencent.mm.modelsimple;

/* loaded from: classes11.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f67305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f67306e;

    public y0(z0 z0Var, int i16) {
        this.f67306e = z0Var;
        this.f67305d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        new k0(this.f67305d).doScene(this.f67306e.dispatcher(), new x0(this));
    }
}

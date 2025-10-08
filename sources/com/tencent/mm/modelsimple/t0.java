package com.tencent.mm.modelsimple;

/* loaded from: classes11.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f67268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f67269e;

    public t0(v0 v0Var, int i16) {
        this.f67269e = v0Var;
        this.f67268d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        new k0(this.f67268d).doScene(this.f67269e.dispatcher(), new s0(this));
    }

    public String toString() {
        return super.toString() + "|onGYNetEnd1";
    }
}

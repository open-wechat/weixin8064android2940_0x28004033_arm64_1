package com.tencent.mm.sdk.platformtools;

/* loaded from: classes11.dex */
public class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v3 f182535d;

    public u3(x3 x3Var, v3 v3Var) {
        this.f182535d = v3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f182535d.a();
        x3.b().postAtFrontOfQueue(new t3(this));
    }

    public String toString() {
        return super.toString() + "|" + this.f182535d.toString();
    }
}

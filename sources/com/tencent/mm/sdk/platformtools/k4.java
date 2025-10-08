package com.tencent.mm.sdk.platformtools;

/* loaded from: classes11.dex */
public class k4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n4 f182308d;

    /* renamed from: e */
    public final /* synthetic */ Runnable f182309e;

    /* renamed from: f */
    public final /* synthetic */ m4 f182310f;

    public k4(m4 m4Var, n4 n4Var, Runnable runnable) {
        this.f182310f = m4Var;
        this.f182308d = n4Var;
        this.f182309e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f182310f.f182338f.f182404q) {
            m4.a(this.f182310f, this.f182308d);
        }
        synchronized (this.f182310f.f182338f) {
            o4 o4Var = this.f182310f.f182338f;
            o4Var.f182400m--;
        }
        Runnable runnable = this.f182309e;
        if (runnable != null) {
            runnable.run();
        }
    }
}

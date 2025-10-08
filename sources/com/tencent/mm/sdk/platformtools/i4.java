package com.tencent.mm.sdk.platformtools;

/* loaded from: classes11.dex */
public class i4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n4 f182148d;

    public i4(m4 m4Var, n4 n4Var) {
        this.f182148d = n4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        try {
            this.f182148d.f182355e.await();
        } catch (InterruptedException unused) {
        }
    }
}

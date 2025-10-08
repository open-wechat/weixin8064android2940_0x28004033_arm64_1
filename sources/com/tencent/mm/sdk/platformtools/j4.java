package com.tencent.mm.sdk.platformtools;

/* loaded from: classes11.dex */
public class j4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Runnable f182298d;

    public j4(m4 m4Var, Runnable runnable) {
        this.f182298d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.f182298d;
        runnable.run();
        n6.f182357a.remove(runnable);
    }
}

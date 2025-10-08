package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f95647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f95648e;

    public p3(q3 q3Var, String str) {
        this.f95648e = q3Var;
        this.f95647d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String strQ = com.tencent.mm.vfs.w6.q(this.f95647d);
        n70.d0 d0Var = (n70.d0) bv4.n0.c(n70.d0.class);
        String str = this.f95648e.f95670b;
        ((m70.g) d0Var).getClass();
        yy0.x0.f440511a.b(strQ, str);
    }
}

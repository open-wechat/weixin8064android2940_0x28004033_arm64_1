package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f64737d = new d1();

    @Override // java.lang.Runnable
    public final void run() {
        MemInfo memInfoB = MemInfo.f34508p.b();
        e1 e1Var = e1.f64740a;
        e1.a(e1Var, memInfoB, 2000, 0L);
        e1Var.c().f336967h.invoke(memInfoB);
        e1Var.b().f336967h.invoke(memInfoB);
    }
}

package com.tencent.mm.feature.performance;

import android.os.Handler;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class f implements Runnable {

    /* renamed from: g */
    public static final AtomicInteger f63618g = new AtomicInteger(0);

    /* renamed from: d */
    public final int f63619d;

    /* renamed from: e */
    public final String f63620e;

    /* renamed from: f */
    public boolean f63621f;

    public f(int i16, String moduleName, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 4) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        this.f63619d = i16;
        this.f63620e = moduleName;
        this.f63621f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        wg.u uVarE;
        nh.h1 h1Var;
        if (this.f63621f) {
            return;
        }
        d dVar = q.f63685d;
        if (d.a(dVar) == null || (uVarE = nh.d.e()) == null || (h1Var = (nh.h1) uVarE.f391888h.i(nh.h1.class)) == null) {
            return;
        }
        Handler handlerA = d.a(dVar);
        kotlin.jvm.internal.o.d(handlerA);
        handlerA.post(new e(this, h1Var));
    }
}

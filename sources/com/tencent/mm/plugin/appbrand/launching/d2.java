package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public abstract class d2 {

    /* renamed from: a, reason: collision with root package name */
    public static final s1 f79673a = new y1();

    public static final t1 a(com.tencent.mm.plugin.appbrand.k6 runtime, di5.l function) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(function, "function");
        ICommLibReader iCommLibReaderL2 = runtime.l2(false);
        if (iCommLibReaderL2 != null) {
            function.invoke(iCommLibReaderL2);
            return null;
        }
        s1 s1Var = f79673a;
        c2 c2Var = new c2(runtime);
        y1 y1Var = (y1) s1Var;
        y1Var.getClass();
        y1Var.f80519a.computeIfAbsent(runtime, new x1(c2Var));
        y1Var.getClass();
        Object obj = y1Var.f80519a.get(runtime);
        kotlin.jvm.internal.o.d(obj);
        w1 w1Var = (w1) obj;
        w1Var.b(function);
        return w1Var;
    }
}

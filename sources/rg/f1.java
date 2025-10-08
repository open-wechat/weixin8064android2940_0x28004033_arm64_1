package rg;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class f1 {
    public f1(kotlin.jvm.internal.i iVar) {
    }

    public final g1 a(String target, String callback, int i16, Object obj) {
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(callback, "callback");
        g1 g1Var = (g1) ((wi.g) g1.f345288h.getValue()).b();
        g1Var.f345293e = ((AtomicInteger) g1.f345287g.getValue()).getAndIncrement();
        g1Var.f345289a = target;
        g1Var.f345290b = callback;
        g1Var.f345291c = i16;
        g1Var.f345292d = obj;
        return g1Var;
    }
}

package fv;

import gv.h1;
import gv.i1;
import rd5.t0;

/* loaded from: classes8.dex */
public interface t {
    static void a7(t tVar, s strategy, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestPreLayoutWhenExpose");
        }
        if ((i16 & 1) != 0) {
            strategy = s.f233750d;
        }
        i1 i1Var = (i1) tVar;
        i1Var.getClass();
        kotlin.jvm.internal.o.g(strategy, "strategy");
        if (i1Var.cb()) {
            ((t0) t0.f344539d).j(new h1(i1Var, strategy), 1500L);
        }
    }
}

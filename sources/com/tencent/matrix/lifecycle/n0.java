package com.tencent.matrix.lifecycle;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {
    public n0(q0 q0Var) {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Executor executor = q0.f34193a.f34182a;
        if (executor != null) {
            return executor;
        }
        h0 h0Var = new h0();
        return new j0(this, h0Var, 0, 5, 30L, TimeUnit.SECONDS, h0Var, l0.f34115d, new m0(h0Var));
    }
}

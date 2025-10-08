package com.tencent.mm.plugin.multitask;

/* loaded from: classes9.dex */
public interface m0 extends b93.f {
    static /* synthetic */ void b(m0 m0Var, Boolean bool, Boolean bool2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMultiTaskFloatBall");
        }
        if ((i16 & 1) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i16 & 2) != 0) {
            bool2 = Boolean.FALSE;
        }
        m0Var.i(bool, bool2);
    }

    static /* synthetic */ void d(m0 m0Var, Boolean bool, Boolean bool2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideMultiTaskFloatBall");
        }
        if ((i16 & 1) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i16 & 2) != 0) {
            bool2 = Boolean.FALSE;
        }
        m0Var.j(bool, bool2);
    }

    void a();

    float c();

    void e(int i16);

    void i(Boolean bool, Boolean bool2);

    void j(Boolean bool, Boolean bool2);
}

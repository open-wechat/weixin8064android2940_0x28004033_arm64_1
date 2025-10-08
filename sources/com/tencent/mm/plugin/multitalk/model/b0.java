package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public interface b0 {
    static /* synthetic */ a0 a(b0 b0Var, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLargeRenderTarget");
        }
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        return b0Var.e(i16);
    }

    a0 c(String str);

    void d();

    a0 e(int i16);
}

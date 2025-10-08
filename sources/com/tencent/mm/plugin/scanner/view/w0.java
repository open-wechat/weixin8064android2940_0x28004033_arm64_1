package com.tencent.mm.plugin.scanner.view;

/* loaded from: classes3.dex */
public interface w0 {
    static /* synthetic */ void a(w0 w0Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccessAnimationEnd");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        w0Var.b(z16);
    }

    void b(boolean z16);

    void c();
}

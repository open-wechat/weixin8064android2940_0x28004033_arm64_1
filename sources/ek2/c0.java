package ek2;

import java.util.List;

/* loaded from: classes3.dex */
public interface c0 {
    static /* synthetic */ void g(c0 c0Var, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVideoPlayOverTime");
        }
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        c0Var.b(i16);
    }

    void a(boolean z16, List list, List list2);

    void b(int i16);

    void c(int i16, int i17);

    default void d() {
    }

    void f();

    void i(int i16);

    void j(int i16);

    void k();

    void l(int i16, int i17);
}

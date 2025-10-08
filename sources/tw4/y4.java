package tw4;

/* loaded from: classes4.dex */
public interface y4 {
    static void a(y4 y4Var, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: smoothScrollTo");
        }
        if ((i18 & 2) != 0) {
            i17 = -1;
        }
        b5 b5Var = (b5) y4Var;
        b5Var.e(i16 - b5Var.c(), i17);
    }

    static /* synthetic */ void b(y4 y4Var, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: smoothScrollBy");
        }
        if ((i18 & 2) != 0) {
            i17 = -1;
        }
        ((b5) y4Var).e(i16, i17);
    }
}

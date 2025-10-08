package p62;

import wq4.j47;

/* loaded from: classes3.dex */
public interface l0 {
    static /* synthetic */ void w0(l0 l0Var, boolean z16, j47 j47Var, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreData");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            j47Var = null;
        }
        l0Var.M(z16, j47Var, lVar);
    }

    void M(boolean z16, j47 j47Var, di5.l lVar);

    boolean i1(int i16, j47 j47Var);
}

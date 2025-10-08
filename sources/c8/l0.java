package c8;

import android.util.Pair;

/* loaded from: classes15.dex */
public abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f20571a = new i0();

    public abstract int a(Object obj);

    public final int b(int i16, j0 j0Var, k0 k0Var, int i17) {
        int i18 = e(i16, j0Var, false).f20516c;
        if (h(i18, k0Var).f20550d != i16) {
            return i16 + 1;
        }
        int iC = c(i18, i17);
        if (iC == -1) {
            return -1;
        }
        return h(iC, k0Var).f20549c;
    }

    public int c(int i16, int i17) {
        if (i17 == 0) {
            if (i16 == j() - 1) {
                return -1;
            }
            return i16 + 1;
        }
        if (i17 == 1) {
            return i16;
        }
        if (i17 != 2) {
            throw new IllegalStateException();
        }
        if (i16 == j() - 1) {
            return 0;
        }
        return i16 + 1;
    }

    public final j0 d(int i16, j0 j0Var) {
        return e(i16, j0Var, false);
    }

    public abstract j0 e(int i16, j0 j0Var, boolean z16);

    public abstract int f();

    public final Pair g(k0 k0Var, j0 j0Var, int i16, long j16, long j17) {
        j9.a.c(i16, 0, j());
        i(i16, k0Var, false, j17);
        if (j16 == -9223372036854775807L) {
            j16 = k0Var.f20551e;
            if (j16 == -9223372036854775807L) {
                return null;
            }
        }
        int i17 = k0Var.f20549c;
        long j18 = k0Var.f20553g + j16;
        long j19 = e(i17, j0Var, false).f20517d;
        while (j19 != -9223372036854775807L && j18 >= j19 && i17 < k0Var.f20550d) {
            j18 -= j19;
            i17++;
            j19 = e(i17, j0Var, false).f20517d;
        }
        return Pair.create(Integer.valueOf(i17), Long.valueOf(j18));
    }

    public final k0 h(int i16, k0 k0Var) {
        return i(i16, k0Var, false, 0L);
    }

    public abstract k0 i(int i16, k0 k0Var, boolean z16, long j16);

    public abstract int j();

    public final boolean k() {
        return j() == 0;
    }
}

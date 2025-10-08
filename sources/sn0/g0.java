package sn0;

import com.tencent.mm.storage.i8;
import ww.j1;

/* loaded from: classes7.dex */
public interface g0 extends bv4.m {
    public static final f0 U0 = f0.f357588a;

    static i8 S1(String str, long j16) {
        return U0.k(str, j16);
    }

    static i8 T8(String str, long j16) {
        return U0.l(str, j16);
    }

    static i8 Ve(String str, long j16, boolean z16) {
        return U0.o(str, j16, z16);
    }

    static i8 ch(String str, long j16) {
        return U0.n(str, j16);
    }

    static int g7(String str, long j16) {
        return U0.b(str, j16);
    }

    static /* synthetic */ i8 qd(g0 g0Var, String str, long j16, Boolean bool, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: privateGetMsgById");
        }
        if ((i16 & 4) != 0) {
            bool = Boolean.FALSE;
        }
        return ((j1) g0Var).aa(str, j16, bool);
    }
}

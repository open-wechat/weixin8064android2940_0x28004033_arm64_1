package do5;

import com.tencent.unit_rc.BaseProxyObject;
import gf5.ec0;
import gf5.kb0;
import gf5.kc0;
import urgen.ur_2BA9.UR_C8FE;

/* loaded from: classes9.dex */
public class n extends BaseProxyObject implements m {
    public void G0() {
        UR_C8FE.UR_E80B(getCppPointer());
    }

    public void Z0() {
        UR_C8FE.UR_2D39(getCppPointer());
    }

    public float b() {
        return UR_C8FE.UR_85BD(getCppPointer());
    }

    public int c() {
        return UR_C8FE.UR_0CED(getCppPointer());
    }

    public void c1(long j16) {
        UR_C8FE.UR_4076(getCppPointer(), j16);
    }

    public long g() {
        return UR_C8FE.UR_6033(getCppPointer());
    }

    public String g0() {
        return UR_C8FE.UR_C89D(getCppPointer());
    }

    public long h() {
        return UR_C8FE.UR_2FF2(getCppPointer());
    }

    public long j() {
        return UR_C8FE.UR_16B3(getCppPointer());
    }

    public a j0() {
        return (a) UR_C8FE.UR_096B(getCppPointer());
    }

    public void o0() {
        UR_C8FE.UR_39F9(getCppPointer());
    }

    public kc0 q1() {
        int iUR_6258 = UR_C8FE.UR_6258(getCppPointer());
        kc0 kc0Var = iUR_6258 != 0 ? iUR_6258 != 1 ? iUR_6258 != 2 ? iUR_6258 != 3 ? null : kc0.Paused : kc0.Loading : kc0.Playing : kc0.Idle;
        kotlin.jvm.internal.o.d(kc0Var);
        return kc0Var;
    }

    public kb0 r0() {
        byte[] bArrUR_AA1E = UR_C8FE.UR_AA1E(getCppPointer());
        if (bArrUR_AA1E != null) {
            return (kb0) y.b(bArrUR_AA1E, new kb0());
        }
        return null;
    }

    public void r1(ec0 config) {
        kotlin.jvm.internal.o.g(config, "config");
        byte[] byteArray = config.toByteArray();
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_C8FE.UR_69B0(cppPointer, byteArray);
    }

    public void stop() {
        UR_C8FE.UR_045B(getCppPointer());
    }
}

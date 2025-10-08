package vx0;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import mx0.b0;
import ox0.i2;

/* loaded from: classes4.dex */
public abstract class g {
    public static String a(d3 d3Var) {
        if (d3Var == null || !d3.d4(d3Var.h1()) || x8.K0(d3Var.V0())) {
            return null;
        }
        String strNa = ((i2) ((b0) n0.c(b0.class))).Na(d3Var.V0(), d3Var.O0());
        if (x8.K0(strNa)) {
            return null;
        }
        return "\uff20" + strNa;
    }

    public static String b(d3 d3Var) {
        if (d3Var == null || !d3.g4(d3Var.h1()) || x8.K0(d3Var.V0())) {
            return null;
        }
        String strNa = ((i2) ((b0) n0.c(b0.class))).Na(d3Var.V0(), d3Var.O0());
        if (x8.K0(strNa)) {
            return null;
        }
        return "\uff20" + strNa;
    }

    public static String c(String str, String str2) {
        String strNa = ((i2) ((b0) n0.c(b0.class))).Na(str, str2);
        if (x8.K0(strNa)) {
            return null;
        }
        return "\uff20" + strNa;
    }
}

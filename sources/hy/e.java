package hy;

import android.util.Base64;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import et1.h0;
import et1.p;
import et1.t;
import et1.v;
import gf5.g6;
import gf5.x5;
import java.io.IOException;
import kotlin.jvm.internal.o;
import oh5.f0;
import urgen.ur_E2DE.UR_4D54;

@cv4.b
/* loaded from: classes9.dex */
public final class e extends w implements np.m {
    public void aa(np.a context, x5 jumpInfo, di5.l lVar) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        int i16 = v.f223836d;
        t tVar = (t) UR_4D54.UR_1332();
        h0 h0Var = null;
        if (tVar == null) {
            m2.e("ECS_O.service", "EcsOpenService_UrCpp is null", null);
            return;
        }
        p pVarC = b.c(context);
        v vVar = (v) tVar;
        byte[] byteArray = jumpInfo.toByteArray();
        if (lVar != null) {
            h0Var = new h0();
            h0Var.f223820e = lVar;
        }
        long cppPointer = vVar.getCppPointer();
        o.d(byteArray);
        UR_4D54.UR_6E69(cppPointer, byteArray, pVarC, h0Var);
    }

    public void da(np.a context, String jumpInfoBase64Str, di5.l lVar) {
        o.g(context, "context");
        o.g(jumpInfoBase64Str, "jumpInfoBase64Str");
        try {
            byte[] bArrDecode = Base64.decode(jumpInfoBase64Str, 0);
            o.f(bArrDecode, "decode(...)");
            fa(context, bArrDecode, lVar);
        } catch (IllegalArgumentException e16) {
            m2.n("ECS_O.service", e16, "hy: invalid base64", new Object[0]);
        }
    }

    public void fa(np.a context, byte[] jumpInfoBytes, di5.l lVar) {
        o.g(context, "context");
        o.g(jumpInfoBytes, "jumpInfoBytes");
        try {
            x5 from = new x5().parseFrom(jumpInfoBytes);
            f0 f0Var = null;
            if (!(from instanceof x5)) {
                from = null;
            }
            if (from != null) {
                aa(context, from, lVar);
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                m2.o("ECS_O.service", "hy: can not parse bytes to EcsJumpInfo with size " + jumpInfoBytes.length, new Object[0]);
            }
        } catch (IOException e16) {
            m2.n("ECS_O.service", e16, "hy: failed when parse", new Object[0]);
        }
    }

    public void ga(np.a context, x5 jumpInfo, g6 g6Var, di5.l lVar) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        int i16 = v.f223836d;
        t tVar = (t) UR_4D54.UR_1332();
        h0 h0Var = null;
        if (tVar == null) {
            m2.e("ECS_O.service", "EcsOpenService_UrCpp is null", null);
            return;
        }
        p pVarC = b.c(context);
        if (g6Var == null) {
            g6Var = new g6();
        }
        v vVar = (v) tVar;
        byte[] byteArray = jumpInfo.toByteArray();
        byte[] byteArray2 = g6Var.toByteArray();
        if (lVar != null) {
            h0Var = new h0();
            h0Var.f223820e = lVar;
        }
        long cppPointer = vVar.getCppPointer();
        o.d(byteArray);
        o.d(byteArray2);
        UR_4D54.UR_E604(cppPointer, byteArray, pVarC, byteArray2, h0Var);
    }

    public void ma(np.a context, byte[] jumpInfoBytes, g6 g6Var, di5.l lVar) {
        o.g(context, "context");
        o.g(jumpInfoBytes, "jumpInfoBytes");
        try {
            x5 from = new x5().parseFrom(jumpInfoBytes);
            f0 f0Var = null;
            if (!(from instanceof x5)) {
                from = null;
            }
            if (from != null) {
                ga(context, from, g6Var, lVar);
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                m2.o("ECS_O.service", "hy: can not parse bytes to EcsJumpInfo with size " + jumpInfoBytes.length, new Object[0]);
            }
        } catch (IOException e16) {
            m2.n("ECS_O.service", e16, "hy: failed when parse", new Object[0]);
        }
    }
}

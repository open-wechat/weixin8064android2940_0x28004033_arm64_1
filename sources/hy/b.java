package hy;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.unit_rc.BaseObjectDef;
import et1.b0;
import et1.e0;
import et1.h0;
import et1.p;
import et1.q;
import gf5.c6;
import kotlin.jvm.internal.o;
import urgen.ur_E2DE.UR_3301;
import urgen.ur_E2DE.UR_49D9;

/* loaded from: classes12.dex */
public abstract class b {
    public static final a a(p pVar) {
        et1.n aVar;
        o.g(pVar, "<this>");
        q qVar = (q) pVar;
        et1.l lVarG0 = qVar.g0();
        if (lVarG0 != null) {
            et1.m mVar = (et1.m) lVarG0;
            synchronized (mVar) {
                if (mVar.f223826d[3]) {
                    aVar = mVar.f223829g;
                } else {
                    BaseObjectDef baseObjectDefUR_13BD = UR_49D9.UR_13BD(mVar.getCppPointer());
                    synchronized (mVar) {
                        mVar.f223829g = (et1.n) baseObjectDefUR_13BD;
                        mVar.f223826d[3] = true;
                    }
                    aVar = (et1.n) baseObjectDefUR_13BD;
                }
            }
        } else {
            aVar = null;
        }
        if (aVar == null || !(aVar instanceof a)) {
            aVar = new a();
            et1.l lVarG02 = qVar.g0();
            if (lVarG02 != null) {
                UR_49D9.UR_8252(((et1.m) lVarG02).getCppPointer(), aVar);
            }
        }
        return (a) aVar;
    }

    public static final np.a b(p pVar) {
        c6 c6Var;
        di5.p e0Var;
        di5.p pVar2;
        o.g(pVar, "<this>");
        Context context = a(pVar).f265596d;
        if (context == null) {
            context = a3.f181960a;
        }
        if (context == null) {
            context = a3.f181960a;
        }
        o.d(context);
        np.a aVar = new np.a(context);
        q qVar = (q) pVar;
        et1.l lVarG0 = qVar.g0();
        if (lVarG0 != null) {
            ((et1.m) lVarG0).g0();
        }
        synchronized (qVar) {
            if (qVar.f223832d[1]) {
                c6Var = qVar.f223834f;
            } else {
                c6Var = (c6) et1.i.a(UR_3301.UR_D9E1(qVar.getCppPointer()), new c6());
                synchronized (qVar) {
                    qVar.f223834f = c6Var;
                    qVar.f223832d[1] = true;
                }
            }
        }
        o.g(c6Var, "<set-?>");
        aVar.f313046b = c6Var;
        synchronized (qVar) {
            if (qVar.f223832d[2]) {
                pVar2 = qVar.f223835g;
            } else {
                b0 b0Var = (b0) UR_3301.UR_8F38(qVar.getCppPointer());
                if (b0Var == null) {
                    pVar2 = null;
                } else {
                    if (!(b0Var instanceof h0) || (e0Var = ((h0) b0Var).f223819d) == null) {
                        e0Var = new e0(b0Var);
                    }
                    pVar2 = e0Var;
                }
                synchronized (qVar) {
                    qVar.f223835g = pVar2;
                    qVar.f223832d[2] = true;
                }
            }
        }
        aVar.f313047c = pVar2;
        np.c cVar = a(pVar).f265597e;
        o.g(cVar, "<set-?>");
        aVar.f313048d = cVar;
        return aVar;
    }

    public static final p c(np.a aVar) {
        h0 h0Var;
        o.g(aVar, "<this>");
        int i16 = q.f223831h;
        p pVar = (p) UR_3301.UR_21C5(2);
        if (pVar != null) {
            a(pVar).f265596d = aVar.f313045a;
        }
        if (pVar != null) {
            c6 data = aVar.f313046b;
            o.g(data, "data");
            byte[] byteArray = data.toByteArray();
            long cppPointer = ((q) pVar).getCppPointer();
            o.d(byteArray);
            UR_3301.UR_4DDC(cppPointer, byteArray);
        }
        if (pVar != null) {
            di5.p pVar2 = aVar.f313047c;
            q qVar = (q) pVar;
            if (pVar2 == null) {
                h0Var = null;
            } else {
                h0 h0Var2 = new h0();
                h0Var2.f223819d = pVar2;
                h0Var = h0Var2;
            }
            UR_3301.UR_F932(qVar.getCppPointer(), h0Var);
        }
        if (pVar != null) {
            np.c value = aVar.f313048d;
            o.g(value, "value");
            a(pVar).f265597e = value;
        }
        return pVar;
    }
}

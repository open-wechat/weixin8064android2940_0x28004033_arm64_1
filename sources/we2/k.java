package we2;

import android.content.Context;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.a3;
import dz0.w6;
import g32.i4;
import kotlin.coroutines.Continuation;
import nt0.kc;
import wq4.al2;
import wq4.nk2;
import wq4.pr2;
import wq4.rq0;
import wq4.w96;

/* loaded from: classes2.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public static Object b(k kVar, String str, pr2 pr2Var, c65.c cVar, long j16, ra raVar, Continuation continuation, int i16, Object obj) {
        long j17 = (i16 & 8) != 0 ? 0L : j16;
        ra raVar2 = (i16 & 16) != 0 ? null : raVar;
        kVar.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        u0 u0Var = u0.f391426a;
        StringBuilder sb6 = new StringBuilder("fetchImpl \uff08lifeCycleKeeper=");
        sb6.append(cVar);
        sb6.append(") id=");
        rq0 rq0Var = (rq0) pr2Var.getCustom(1);
        sb6.append(rq0Var != null ? new Long(rq0Var.getLong(5)) : null);
        sb6.append(",tabTYpe=");
        sb6.append(pr2Var.getInteger(10));
        sb6.append(", pullType=");
        sb6.append(pr2Var.getInteger(5));
        sb6.append(",reddot objectId=");
        sb6.append(ah0.v.t(pr2Var.getLong(7)));
        sb6.append("(bypass null=");
        sb6.append(pr2Var.getByteString(8) == null);
        sb6.append("),delayLoading=");
        sb6.append(j17);
        u0Var.m(str, sb6.toString());
        qp2.j jVar = (qp2.j) pr2Var.d();
        if (j17 > 0) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            qp2.j.r(jVar, context, null, j17, 2, null);
        }
        ma5.g gVarJ = jVar.j();
        if (cVar != null) {
            gVarJ.m(cVar);
        }
        gVarJ.K(new j(str, pr2Var, nVar, raVar2));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public static /* synthetic */ pr2 d(k kVar, ra raVar, al2 al2Var, com.tencent.mm.protobuf.g gVar, int i16, int i17, w96 w96Var, int i18, Object obj) {
        if ((i18 & 32) != 0) {
            w96Var = null;
        }
        return kVar.c(raVar, al2Var, gVar, i16, i17, w96Var);
    }

    public final int a(int i16) {
        if (i16 == 0) {
            return 0;
        }
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                i17 = 9;
                if (i16 != 9) {
                    return i16;
                }
            }
        }
        return i17;
    }

    public final pr2 c(ra raVar, al2 al2Var, com.tencent.mm.protobuf.g gVar, int i16, int i17, w96 w96Var) {
        nk2 nk2Var;
        nk2 nk2Var2;
        com.tencent.mm.protobuf.g byteString = null;
        if (i16 != 28) {
            boolean z16 = false;
            if (!(raVar != null && raVar.field_ctrInfo.f404135e == 400000) || i16 != 23) {
                if (raVar != null && raVar.field_ctrInfo.f404135e == 400001) {
                    z16 = true;
                }
                if (!z16 || i16 != 24) {
                    raVar = null;
                }
            }
        }
        pr2 pr2Var = new pr2();
        i4 i4Var = i4.f235504a;
        pr2Var.set(1, i4Var.b(7017, al2Var));
        pr2Var.set(2, gVar);
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(w6.class).a(to2.c0.class)).C3();
        pr2Var.set(3, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        pr2Var.set(4, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        pr2Var.set(5, Integer.valueOf(i17));
        pr2Var.set(6, i4Var.m());
        pr2Var.set(7, Long.valueOf((raVar == null || (nk2Var2 = raVar.N) == null) ? 0L : nk2Var2.getLong(3)));
        if (raVar != null && (nk2Var = raVar.N) != null) {
            byteString = nk2Var.getByteString(7);
        }
        pr2Var.set(8, byteString);
        pr2Var.set(9, Long.valueOf(kc.c()));
        pr2Var.set(10, Integer.valueOf(i16));
        pr2Var.set(11, w96Var);
        return pr2Var;
    }
}

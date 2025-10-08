package m84;

import android.content.Context;
import b94.a2;
import b94.a5;
import b94.c0;
import b94.d0;
import b94.e2;
import b94.k2;
import b94.n1;
import b94.n2;
import b94.p1;
import b94.p2;
import b94.u1;
import b94.w1;
import b94.z1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import gf5.bc0;
import gf5.e30;
import gf5.jx;
import gf5.w00;
import urgen.ur_0025.UR_65C4;
import vj.h9;
import vj.i9;

/* loaded from: classes9.dex */
public final class v {

    /* renamed from: a */
    public static final v f303586a = new v();

    public final n1 a() {
        u1 u1VarA = w1.f13530d.a();
        if (u1VarA == null) {
            return null;
        }
        return ((w1) u1VarA).j0(bc0.TingChatRoom);
    }

    public final boolean b(n1 n1Var) {
        e2 e2VarO0;
        if (n1Var == null) {
            n1Var = a();
        }
        c0 c0VarT1 = (n1Var == null || (e2VarO0 = ((p1) n1Var).o0()) == null) ? null : ((k2) e2VarO0).t1();
        jx jxVarG0 = c0VarT1 != null ? ((d0) c0VarT1).g0() : null;
        if (jxVarG0 == null) {
            m2.s("MicroMsg.TingChatRoomUtil", "gotoTingChatRoom: chatRoomCategoryId is null", null);
            ah0.v.V(u.f303585d);
            return false;
        }
        jx jxVar = new jx();
        jxVar.j(jxVarG0.c());
        h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h9.a(h9VarKa, context, jxVar, null, false, null, 28, null);
        return true;
    }

    public final boolean c(n1 n1Var) {
        z1 z1VarV1;
        n2 n2VarG0;
        if (n1Var == null) {
            return false;
        }
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        e2 e2VarO0 = ((p1) n1Var).o0();
        String username = null;
        if (e2VarO0 != null && (z1VarV1 = ((k2) e2VarO0).v1()) != null && (n2VarG0 = ((a2) z1VarV1).g0()) != null) {
            byte[] bArrUR_14AE = UR_65C4.UR_14AE(((p2) n2VarG0).getCppPointer());
            w00 w00Var = bArrUR_14AE != null ? (w00) a5.b(bArrUR_14AE, new w00()) : null;
            if (w00Var != null) {
                e30 e30Var = w00Var.A[9] ? w00Var.f245668o : new e30();
                if (e30Var != null) {
                    username = e30Var.getUsername();
                }
            }
        }
        return kotlin.jvm.internal.o.b(username, strE);
    }
}

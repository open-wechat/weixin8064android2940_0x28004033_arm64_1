package com.tencent.mm.ui.chatting;

/* loaded from: classes3.dex */
public abstract class ja {
    public static String a(com.tencent.mm.storage.i8 i8Var, rn0.q qVar) {
        com.tencent.mm.pluginsdk.model.app.d dVarO0;
        String str = (qVar == null || com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347459o) || (dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVar.f347459o)) == null || !dVarO0.y0() || !com.tencent.mm.vfs.w6.k(dVarO0.field_fileFullPath)) ? "" : dVarO0.field_fileFullPath;
        return (com.tencent.mm.sdk.platformtools.x8.K0(str) && i8Var != null) ? ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true) : str;
    }

    public static String b(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var, boolean z16) {
        String str;
        if (e0Var == null || e0Var.f66876a <= 0) {
            return null;
        }
        if (e0Var.j() && (str = e0Var.f66880e) != null && com.tencent.mm.vfs.w6.k(str)) {
            return str;
        }
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.t.f378974a.d(e0Var.l()), e0Var.f66880e, null, null);
        if (strBa != null && com.tencent.mm.vfs.w6.k(strBa)) {
            if (!com.tencent.mm.sdk.platformtools.y1.g(strBa)) {
                return strBa;
            }
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            return com.tencent.mm.modelimage.c2.ya().d1(strBa);
        }
        if (!z16) {
            return null;
        }
        String strBa2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378984i, e0Var.f66882g, null, null);
        if (strBa2 == null || !com.tencent.mm.vfs.w6.k(strBa2)) {
            return null;
        }
        if (!com.tencent.mm.sdk.platformtools.y1.g(strBa2)) {
            return strBa2;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        return com.tencent.mm.modelimage.c2.ya().d1(strBa2);
    }

    public static String c(String str, long j16, boolean z16) {
        String strB;
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarD2 = com.tencent.mm.modelimage.c2.ya().D2(str, j16);
        if (e0VarD2 == null || (strB = b(sn0.g0.ch(str, j16), e0VarD2, z16)) == null) {
            return null;
        }
        return strB;
    }

    public static String d(String str, long j16, boolean z16) {
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        String strB = b(sn0.g0.T8(str, j16), com.tencent.mm.modelimage.c2.ya().N2(str, j16), z16);
        if (strB != null) {
            return strB;
        }
        return null;
    }
}

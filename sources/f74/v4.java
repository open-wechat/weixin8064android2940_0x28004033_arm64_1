package f74;

import gf5.ad0;
import gf5.cb0;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.kc0;
import gf5.xc0;
import gf5.yc0;
import java.util.LinkedList;
import urgen.ur_0025.UR_C8FE;
import vj.ka;

/* loaded from: classes9.dex */
public abstract class v4 {
    public static final xc0 a(b94.e2 e2Var) {
        kotlin.jvm.internal.o.g(e2Var, "<this>");
        xc0 xc0Var = new xc0();
        byte[] bArrUR_E47E = UR_C8FE.UR_E47E(((b94.k2) e2Var).getCppPointer());
        if (bArrUR_E47E.length == 0) {
            f("playingTapInfo is empty", "TingKt");
            return null;
        }
        try {
            xc0Var.parseFrom(bArrUR_E47E);
            return xc0Var;
        } catch (Exception e16) {
            f(e16.toString(), null);
            return null;
        }
    }

    public static final ka b(b94.e2 e2Var) {
        kotlin.jvm.internal.o.g(e2Var, "<this>");
        return ka.f383150e.a(((b94.k2) e2Var).c());
    }

    public static final kb0 c(b94.e2 e2Var) {
        kotlin.jvm.internal.o.g(e2Var, "<this>");
        kb0 kb0Var = new kb0();
        byte[] bArrUR_A3CD = UR_C8FE.UR_A3CD(((b94.k2) e2Var).getCppPointer());
        if (bArrUR_A3CD.length == 0) {
            f("playingItem is empty", "TingKt");
            return null;
        }
        try {
            kb0Var.parseFrom(bArrUR_A3CD);
            return kb0Var;
        } catch (Exception e16) {
            f(e16.toString(), null);
            return null;
        }
    }

    public static final ad0 d(b94.e2 e2Var) {
        kotlin.jvm.internal.o.g(e2Var, "<this>");
        byte[] bArrUR_9ACE = UR_C8FE.UR_9ACE(((b94.k2) e2Var).getCppPointer());
        if (bArrUR_9ACE == null) {
            return null;
        }
        if (bArrUR_9ACE.length == 0) {
            return null;
        }
        try {
            return new ad0().parseFrom(bArrUR_9ACE);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void e(String msg, String str) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (str == null) {
            return;
        }
        ".".concat(str);
    }

    public static final void f(String msg, String str) {
        kotlin.jvm.internal.o.g(msg, "msg");
        StringBuilder sb6 = new StringBuilder("MicroMsg.Ting");
        sb6.append(str == null ? "" : ".".concat(str));
        com.tencent.mm.sdk.platformtools.m2.e(sb6.toString(), msg, null);
    }

    public static final void g(String msg, String str) {
        kotlin.jvm.internal.o.g(msg, "msg");
        StringBuilder sb6 = new StringBuilder("MicroMsg.Ting");
        sb6.append(str == null ? "" : ".".concat(str));
        com.tencent.mm.sdk.platformtools.m2.j(sb6.toString(), msg, null);
    }

    public static final gi1.b h(ad0 ad0Var) {
        String listenId;
        LinkedList linkedList;
        LinkedList linkedList2;
        cb0 cb0VarB;
        jx jxVarB;
        String strF;
        cb0 cb0VarB2;
        String listenId2;
        String strF2;
        cb0 cb0VarB3;
        cb0 cb0VarB4;
        jx jxVarB2;
        String strC;
        cb0 cb0VarB5;
        jx jxVarB3;
        cb0 cb0VarB6;
        jx jxVarB4;
        kotlin.jvm.internal.o.g(ad0Var, "<this>");
        boolean[] zArr = ad0Var.f238292n;
        try {
            kb0 kb0VarB = ad0Var.b();
            String str = "";
            if (zArr[3] && kb0VarB != null) {
                gi1.b bVar = new gi1.b();
                bVar.f394651d = 1;
                bVar.f394656i = u4.d(kb0VarB);
                bVar.f394655h = u4.j(kb0VarB);
                bVar.f394657m = u4.c(kb0VarB);
                bVar.f394652e = com.tencent.mm.protobuf.g.b(ad0Var.toByteArray());
                String strB = kb0VarB.b();
                if (strB == null) {
                    strB = "";
                }
                bVar.f394658n = strB;
                fz fzVarD = kb0VarB.d();
                if (fzVarD == null || (listenId2 = fzVarD.getListenId()) == null) {
                    listenId2 = "";
                }
                bVar.f394659o = listenId2;
                fz fzVarD2 = kb0VarB.d();
                bVar.f394660p = fzVarD2 != null ? fzVarD2.f240146e : 0;
                yc0 yc0VarC = ad0Var.c();
                if (yc0VarC != null && (cb0VarB6 = yc0VarC.b()) != null && (jxVarB4 = cb0VarB6.b()) != null) {
                    i = jxVarB4.f241433n;
                }
                bVar.f394661q = i;
                yc0 yc0VarC2 = ad0Var.c();
                if (yc0VarC2 == null || (cb0VarB5 = yc0VarC2.b()) == null || (jxVarB3 = cb0VarB5.b()) == null || (strF2 = jxVarB3.f()) == null) {
                    strF2 = "";
                }
                bVar.f394663r = strF2;
                yc0 yc0VarC3 = ad0Var.c();
                if (yc0VarC3 != null && (cb0VarB4 = yc0VarC3.b()) != null && (jxVarB2 = cb0VarB4.b()) != null && (strC = jxVarB2.c()) != null) {
                    str = strC;
                }
                bVar.f394662q2 = str;
                yc0 yc0VarC4 = ad0Var.c();
                bVar.f394664s = x74.d.l((yc0VarC4 == null || (cb0VarB3 = yc0VarC4.b()) == null) ? null : cb0VarB3.b());
                return bVar;
            }
            yc0 yc0VarC5 = ad0Var.c();
            jx jxVarB5 = (yc0VarC5 == null || (cb0VarB2 = yc0VarC5.b()) == null) ? null : cb0VarB2.b();
            if (zArr[1]) {
                yc0 yc0VarC6 = ad0Var.c();
                if ((yc0VarC6 != null && yc0VarC6.f246374m[3]) && jxVarB5 != null) {
                    gi1.b bVar2 = new gi1.b();
                    bVar2.f394651d = 1;
                    bVar2.f394656i = jxVarB5.d();
                    bVar2.f394655h = jxVarB5.f();
                    bVar2.f394652e = com.tencent.mm.protobuf.g.b(ad0Var.toByteArray());
                    String strC2 = jxVarB5.c();
                    if (strC2 == null) {
                        strC2 = "";
                    }
                    bVar2.f394658n = strC2;
                    bVar2.f394661q = jxVarB5.f241433n;
                    yc0 yc0VarC7 = ad0Var.c();
                    if (yc0VarC7 != null && (cb0VarB = yc0VarC7.b()) != null && (jxVarB = cb0VarB.b()) != null && (strF = jxVarB.f()) != null) {
                        str = strF;
                    }
                    bVar2.f394663r = str;
                    bVar2.f394664s = x74.d.l(jxVarB5);
                    return bVar2;
                }
            }
            yc0 yc0VarC8 = ad0Var.c();
            kb0 kb0Var = (yc0VarC8 == null || (linkedList2 = yc0VarC8.f246371g) == null) ? null : (kb0) ph5.n0.X(linkedList2);
            if (zArr[1]) {
                yc0 yc0VarC9 = ad0Var.c();
                if (((yc0VarC9 == null || (linkedList = yc0VarC9.f246371g) == null || !(linkedList.isEmpty() ^ true)) ? false : true) && kb0Var != null) {
                    gi1.b bVar3 = new gi1.b();
                    bVar3.f394651d = 1;
                    bVar3.f394656i = u4.d(kb0Var);
                    bVar3.f394655h = u4.j(kb0Var);
                    bVar3.f394657m = u4.c(kb0Var);
                    bVar3.f394652e = com.tencent.mm.protobuf.g.b(ad0Var.toByteArray());
                    String strB2 = kb0Var.b();
                    if (strB2 == null) {
                        strB2 = "";
                    }
                    bVar3.f394658n = strB2;
                    fz fzVarD3 = kb0VarB.d();
                    if (fzVarD3 != null && (listenId = fzVarD3.getListenId()) != null) {
                        str = listenId;
                    }
                    bVar3.f394659o = str;
                    fz fzVarD4 = kb0VarB.d();
                    bVar3.f394660p = fzVarD4 != null ? fzVarD4.f240146e : 0;
                    return bVar3;
                }
            }
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Ting.kt", "toAudioPlayInfo fail:" + e16.getLocalizedMessage(), null);
            return null;
        }
    }

    public static final int i(int i16) {
        switch (i16) {
            case 1:
            case 7:
                return 11;
            case 2:
                return 9;
            case 3:
            case 8:
                return 0;
            case 4:
                return 7;
            case 5:
                return 3;
            case 6:
                return 1;
            case 9:
                return 12;
            case 10:
                return 8;
            case 11:
                return 2;
            case 12:
                return 4;
            case 13:
                return 10;
            default:
                return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final iv0.r j(gf5.kb0 r7) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.v4.j(gf5.kb0):iv0.r");
    }

    public static final ka k(kc0 kc0Var) {
        kotlin.jvm.internal.o.g(kc0Var, "<this>");
        int iOrdinal = kc0Var.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? ka.f383151f : ka.f383154i : ka.f383153h : ka.f383152g : ka.f383151f;
    }
}

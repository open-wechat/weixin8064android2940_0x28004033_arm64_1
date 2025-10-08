package lf1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import f74.j;
import f74.m;
import f74.u4;
import f74.w4;
import gf5.d10;
import gf5.e30;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import qa0.t;
import rn0.q;
import s74.m0;
import wq4.rh4;

/* loaded from: classes9.dex */
public final class h {
    public final String a(jx jxVar) {
        String nickname;
        e30 e30VarB = jxVar.b();
        if (e30VarB == null || (nickname = e30VarB.getNickname()) == null) {
            return jxVar.f241457y1[7] ? jxVar.f241432m : "";
        }
        return nickname;
    }

    public final String b(jx jxVar) {
        jxVar.f();
        a(jxVar);
        jxVar.d();
        q qVar = new q();
        qVar.f347435i = 93;
        qVar.f347423f = jxVar.f();
        String strK = x74.d.k(jxVar);
        if (strK == null) {
            strK = "";
        }
        qVar.f347499y = strK;
        qVar.f347427g = a(jxVar);
        j jVar = m.f226833a;
        qVar.f347439j = m.f226834b;
        x74.a aVar = new x74.a();
        aVar.f421283b = jxVar.f241433n;
        aVar.f421284c = x74.d.e(jxVar);
        qVar.f(aVar);
        return q.t(qVar, null, null);
    }

    public final rh4 c(kb0 kb0Var) {
        String strP;
        String strB;
        String strE;
        String strF;
        String strJ;
        String strG;
        String strD;
        String listenId;
        d10 d10VarJ;
        d10 d10VarJ2;
        d10 d10VarJ3;
        d10 d10VarJ4;
        d10 d10VarJ5;
        d10 d10VarJ6;
        rh4 rh4Var = new rh4();
        rh4Var.set(4, u4.c(kb0Var));
        fz fzVarD = kb0Var.d();
        String str = "";
        if (fzVarD == null || (d10VarJ6 = fzVarD.j()) == null || (strP = d10VarJ6.p()) == null) {
            strP = "";
        }
        rh4Var.set(14, strP);
        fz fzVarD2 = kb0Var.d();
        if (fzVarD2 == null || (d10VarJ5 = fzVarD2.j()) == null || (strB = d10VarJ5.b()) == null) {
            strB = "";
        }
        rh4Var.set(5, strB);
        fz fzVarD3 = kb0Var.d();
        if (fzVarD3 == null || (d10VarJ4 = fzVarD3.j()) == null || (strE = d10VarJ4.e()) == null) {
            strE = "";
        }
        rh4Var.set(7, strE);
        d10 d10VarJ7 = kb0Var.d().j();
        if (d10VarJ7 == null || (strF = d10VarJ7.f()) == null) {
            strF = "";
        }
        rh4Var.set(9, strF);
        d10 d10VarJ8 = kb0Var.d().j();
        rh4Var.set(8, Long.valueOf(d10VarJ8 != null ? d10VarJ8.f239164r : 0L));
        rh4Var.set(10, Integer.valueOf(u4.e(kb0Var)));
        fz fzVarD4 = kb0Var.d();
        if (fzVarD4 == null || (d10VarJ3 = fzVarD4.j()) == null || (strJ = d10VarJ3.j()) == null) {
            strJ = "";
        }
        rh4Var.set(11, strJ);
        rh4Var.set(13, ((m0) ((t) n0.c(t.class))).ma(u4.d(kb0Var)));
        fz fzVarD5 = kb0Var.d();
        if (fzVarD5 == null || (d10VarJ2 = fzVarD5.j()) == null || (strG = d10VarJ2.g()) == null) {
            strG = "";
        }
        rh4Var.set(15, strG);
        rh4Var.set(16, u4.d(kb0Var));
        fz fzVarD6 = kb0Var.d();
        if (fzVarD6 == null || (d10VarJ = fzVarD6.j()) == null || (strD = d10VarJ.d()) == null) {
            strD = "";
        }
        rh4Var.set(6, strD);
        fz fzVarD7 = kb0Var.d();
        rh4Var.set(18, Integer.valueOf(fzVarD7 != null ? fzVarD7.f240146e : 0));
        rh4Var.set(19, w4.a(kb0Var));
        fz fzVarD8 = kb0Var.d();
        if (fzVarD8 != null && (listenId = fzVarD8.getListenId()) != null) {
            str = listenId;
        }
        rh4Var.set(20, str);
        StringBuilder sb6 = new StringBuilder("getMusicShareObject listenType: ");
        sb6.append(rh4Var.getInteger(18));
        sb6.append(", listenId: ");
        fz fzVarD9 = kb0Var.d();
        sb6.append(fzVarD9 != null ? fzVarD9.getListenId() : null);
        m2.j("MicroMsg.BizAudioShareHelper", sb6.toString(), null);
        return rh4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d(gf5.kb0 r8) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lf1.h.d(gf5.kb0):java.lang.String");
    }
}

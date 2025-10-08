package a50;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;
import java.util.Map;
import nt0.g9;
import r53.b4;
import r53.i3;

/* loaded from: classes7.dex */
public class e2 implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        wq4.b4 b4Var;
        a63.e eVar = (a63.e) bv4.n0.c(a63.e.class);
        eVar.getClass();
        if (p0Var == null || (b4Var = p0Var.f66635a) == null) {
            m2.e("MicroMsg.SysMsgTemplateImp", "hy: addMsgInfo or addMsgInfo.addMsg is null! should not happen", null);
            return;
        }
        String strG = yy0.j1.g(b4Var.f395287h);
        String strG2 = yy0.j1.g(b4Var.f395284e);
        String strG3 = yy0.j1.g(b4Var.f395285f);
        String strS = nt0.w1.s();
        if (strS == null || !strS.equals(strG2)) {
            strG3 = strG2;
        }
        i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(strG2, b4Var.f395294r);
        boolean z16 = i8VarH2.getMsgId() > 0;
        i8VarH2.v1(b4Var.f395294r);
        if (!p0Var.f66636b || !p0Var.f66638d) {
            i8VarH2.h1(g9.m(strG2, b4Var.f395291o));
        }
        i8VarH2.setType(570425393);
        i8VarH2.g1(strG);
        i8VarH2.p1(0);
        i8VarH2.G1(strG3);
        i8VarH2.r3(b4Var.f395292p);
        g9.n(i8VarH2, p0Var);
        if (z16) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Db(b4Var.f395294r, i8VarH2);
        } else {
            g9.x(i8VarH2);
        }
        x3.h(new a63.h(eVar, str, map, p0Var));
    }
}

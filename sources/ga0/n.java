package ga0;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import ht4.e0;
import java.util.Map;
import l44.a0;
import l44.f0;
import nt0.b2;
import nt0.g9;
import nt0.kc;
import nt0.w1;
import r53.b4;
import rd5.t0;

/* loaded from: classes4.dex */
public class n implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        m2.j("StaticTeenagerModeBecomeGuardianNewXmlReceived", "onNewXmlReceived", null);
        String str2 = (String) map.get(".sysmsg.teenagermodebecomeguardian.guardianusername");
        String str3 = (String) map.get(".sysmsg.teenagermodebecomeguardian.wardusername");
        String str4 = (String) map.get(".sysmsg.teenagermodebecomeguardian.ticket");
        long jU = x8.U((String) map.get(".sysmsg.teenagermodebecomeguardian.becomeguardiantime"), kc.e());
        f0 f0Var = new f0();
        f0Var.field_guardianUserName = str2;
        f0Var.field_wardUserName = str3;
        f0Var.field_ticket = str4;
        f0Var.field_time = jU * 1000;
        n44.j jVar = n44.j.f308728a;
        ((n44.d) ((oh5.n) n44.j.f308731d).getValue()).replace(f0Var);
        if (w1.s().equalsIgnoreCase(str3)) {
            d3 d3VarJ = b2.j(str2);
            int type = d3VarJ.getType();
            e0 e0Var = com.tencent.mm.contact.l.f61773z2;
            d3VarJ.setType(type | 1073741824);
            b2.f0(d3VarJ);
            if (b2.X()) {
                i8 i8Var = new i8();
                i8Var.p1(0);
                i8Var.C1(3);
                i8Var.G1(str2);
                i8Var.h1(g9.m(str2, kc.a() / 1000));
                i8Var.g1(a3.f181964e.getString(R.string.jr9, d3VarJ.l2()));
                i8Var.setType(10000);
                i8Var.i1(i8Var.F0() | 8);
                g9.x(i8Var);
                ((a0) n0.c(a0.class)).d4();
            }
        } else if (w1.s().equalsIgnoreCase(str2)) {
            d3 d3VarJ2 = b2.j(str3);
            int type2 = d3VarJ2.getType();
            e0 e0Var2 = com.tencent.mm.contact.l.f61773z2;
            d3VarJ2.setType(type2 | 536870912);
            b2.f0(d3VarJ2);
        }
        ((t0) t0.f344539d).g(new m(this));
    }
}

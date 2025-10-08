package hh4;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.modelbase.t0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import nt0.g9;
import nt0.n8;
import nt0.x1;
import p53.u0;
import r53.i3;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public class a implements t0 {
    @Override // com.tencent.mm.modelbase.t0
    public void S6(r0 r0Var) {
    }

    @Override // com.tencent.mm.modelbase.t0
    public q0 v5(p0 p0Var) {
        b4 b4Var = p0Var.f66635a;
        if (x8.K0((String) n8.b().q().l(2, ""))) {
            return null;
        }
        String strG = j1.g(b4Var.f395284e);
        String strG2 = j1.g(b4Var.f395285f);
        if (x8.K0(strG) || x8.K0(strG2)) {
            m2.e("MicroMsg.YoExtension", "neither from-user nor to-user can be empty", null);
            return null;
        }
        m2.j("MicroMsg.YoExtension", "from  " + strG + "content " + j1.g(b4Var.f395287h), null);
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        String strC = x1.c(strG);
        i8 i8Var = new i8();
        i8Var.h1(g9.m(strG, (long) b4Var.f395291o));
        i8Var.g1(a3.f181960a.getString(R.string.l56, strC));
        i8Var.setType(10000);
        i8Var.v1(b4Var.f395294r);
        i8Var.G1(strG);
        i8Var.C1(4);
        i8Var.p1(0);
        m2.j("MicroMsg.YoExtension", "insert yo msg %s %s %s %s", Long.valueOf(((u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var)), Long.valueOf(i8Var.P0()), Long.valueOf(i8Var.getCreateTime()), strG);
        return new q0(i8Var, false);
    }
}

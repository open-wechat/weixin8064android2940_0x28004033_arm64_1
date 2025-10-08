package n60;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.repairer.config.friend.RepairerConfigDelContactDelConv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.s6;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import java.io.IOException;
import kotlin.jvm.internal.o;
import nt0.b2;
import o60.b0;
import o60.c0;
import o60.d0;
import o60.e0;
import o60.f0;
import o60.z;
import ox0.i2;
import ox0.j0;
import ox0.x;
import r53.i3;
import r53.p3;
import rg0.j1;
import rx0.t;
import wq4.ao4;
import wq4.b20;
import wq4.go4;
import wq4.z80;

@cv4.b
/* loaded from: classes7.dex */
public class k extends w implements b0, z, c0 {
    public d0 aa() {
        return ((lx0.l) n0.c(lx0.l.class)).sa();
    }

    public e0 da() {
        return ((lx0.l) n0.c(lx0.l.class)).ya();
    }

    public void fa(b20 b20Var) {
        int i16 = b20Var.f395256d;
        com.tencent.mm.plugin.messenger.foundation.i iVar = com.tencent.mm.plugin.messenger.foundation.i.f139882a;
        if (i16 != 400) {
            if (i16 == 402) {
                z80 z80Var = new z80();
                try {
                    z80Var.parseFrom(b20Var.f395257e.f405660f.f181696a);
                    boolean z16 = qy1.d.g().c(new RepairerConfigDelContactDelConv()) == 1;
                    m2.j("MicroMsg.Openim.NetsceneOpenIMSync", "processDelContact user:%s isDelContactDelConv\uff1a%s", z80Var.f415821d, Boolean.valueOf(z16));
                    iVar.d(((u1) ((i3) j1.s(i3.class))).fa().n(z80Var.f415821d, true));
                    if (z16) {
                        ((u1) ((i3) j1.s(i3.class))).ga().k(z80Var.f415821d);
                    }
                    b2.D0(z80Var.f415821d);
                    return;
                } catch (IOException e16) {
                    m2.e("MicroMsg.Openim.NetsceneOpenIMSync", "processDelContact error:%s", e16);
                    return;
                }
            }
            if (i16 == 403) {
                try {
                    ao4 ao4Var = new ao4();
                    ao4Var.parseFrom(b20Var.f395257e.f405660f.f181696a);
                    m2.j("MicroMsg.Openim.NetsceneOpenIMSync", "processModChatroomContact %s", ao4Var.f394940d);
                    vx0.c.c(ao4Var, -1, ao4Var.f394941e);
                    return;
                } catch (IOException e17) {
                    m2.e("MicroMsg.Openim.NetsceneOpenIMSync", "processModChatroomContact error:%s", e17);
                    return;
                }
            }
            if (i16 == 404) {
                go4 go4Var = new go4();
                try {
                    go4Var.parseFrom(b20Var.f395257e.f405660f.f181696a);
                    m2.j("MicroMsg.Openim.NetsceneOpenIMSync", "processNeedGetContact %s", go4Var.f400107d);
                    j1.n().f345592b.g(new x(go4Var.f400107d, "", ""));
                    return;
                } catch (IOException e18) {
                    m2.e("MicroMsg.Openim.NetsceneOpenIMSync", "processNeedGetContact error:%s", e18);
                    return;
                }
            }
            return;
        }
        go4 go4Var2 = new go4();
        try {
            go4Var2.parseFrom(b20Var.f395257e.f405660f.f181696a);
            m2.j("MicroMsg.Openim.NetsceneOpenIMSync", "processModContact %s", go4Var2.f400107d);
            d3 d3VarA = j0.a(go4Var2);
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(d3VarA.h1(), true);
            m2.j("MicroMsg.Openim.NetsceneOpenIMSync", "openim_processModContact user:%s nick:%s remark:%s, source:%d, sex%d, appId:%s, customDetail:%s, customDetailVisible:%d\uff0c type:%d, type2:%s, wordingId:%s, typeInConv:%s, type2InConv:%s isMute:%s", d3VarA.h1(), d3VarA.S0(), d3VarA.F0(), Integer.valueOf(d3VarA.getSource()), Integer.valueOf(d3VarA.I), d3VarA.V0(), d3VarA.C1, Integer.valueOf(d3VarA.B1), Integer.valueOf(d3VarA.getType()), Long.valueOf(d3VarA.g1()), d3VarA.O0(), Boolean.valueOf(d3VarA.C2()), Boolean.valueOf(d3VarA.D2()), Boolean.valueOf(b2.N(d3VarA)));
            if ((d3VarN == null || d3VarN.u2() || !d3VarA.u2()) ? false : true) {
                iVar.b(d3VarA);
            }
            ((u1) ((i3) j1.s(i3.class))).fa().l0(d3VarA);
            if (d3VarA.u2()) {
                String strH1 = d3VarA.h1();
                s6 s6Var = (s6) ((u1) ((i3) j1.s(i3.class))).sa();
                if (s6Var != null) {
                    boolean zM1 = s6Var.m1(strH1, 1);
                    if (!zM1) {
                        zM1 = s6Var.m1(d3VarA.Q0(), 1);
                    }
                    m2.j("MicroMsg.Openim.NetsceneOpenIMSync", "processModContact, update state(ADDED) FMessageConversation, ret = " + zM1, null);
                }
            }
            if (!d3VarA.z2()) {
                ((u1) ((i3) j1.s(i3.class))).ga().X(d3VarA.h1());
            } else if (((u1) ((i3) j1.s(i3.class))).ga().M(d3VarA.h1())) {
                m2.s("MicroMsg.Openim.NetsceneOpenIMSync", "openim_processModContact is already placeTop", null);
            } else {
                ((u1) ((i3) j1.s(i3.class))).ga().U(d3VarA.h1());
            }
            ((k05.c) ((iw.j) n0.c(iw.j.class))).Ia(d3VarA.h1(), d3VarN);
            ((i2) ((mx0.b0) n0.c(mx0.b0.class))).fa(go4Var2.f400120t, go4Var2.f400122v, 0);
            j0.c(go4Var2);
            j0.e(go4Var2);
            j0.d(go4Var2);
            j1.i();
            v9 v9VarG0 = ((x9) ((u1) ((i3) j1.s(i3.class))).Ra()).G0(d3VarA.h1());
            if (v9VarG0 == null || x8.K0(v9VarG0.field_encryptUsername)) {
                return;
            }
            String str = v9VarG0.field_conRemark;
            p3 p3Var = (p3) n0.c(p3.class);
            String strH12 = d3VarA.h1();
            ((lo.h) p3Var).getClass();
            ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new t(strH12, str));
            j1.i();
            ((x9) ((u1) ((i3) j1.s(i3.class))).Ra()).x0(d3VarA.h1());
            d3VarA.y1(v9VarG0.field_conRemark);
            ((u1) ((i3) j1.s(i3.class))).fa().l0(d3VarA);
        } catch (IOException e19) {
            m2.e("MicroMsg.Openim.NetsceneOpenIMSync", "processModContact error:%s", e19);
        }
    }

    public o60.a ga(Context context, String str, int i16, byte[] bArr, String str2, boolean z16, f0 f0Var) {
        o.g(context, "context");
        q60.e eVar = new q60.e(context, str, i16, bArr, str2, z16, f0Var);
        eVar.d();
        return eVar;
    }
}

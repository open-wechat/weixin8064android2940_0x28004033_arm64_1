package com.tencent.mm.plugin.messenger.foundation;

import android.text.TextUtils;
import com.tencent.mm.repairer.config.friend.RepairerConfigDelContactDelConv;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e3;
import com.tencent.mm.storage.e9;
import com.tencent.mm.storage.o3;
import gl.d4;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import r53.g4;
import r53.i3;
import r53.j4;
import r53.l4;
import r53.y3;
import wq4.b20;
import wq4.j50;
import wq4.j80;
import wq4.ml4;
import wq4.rw3;
import wq4.s4;
import wq4.uc4;

/* loaded from: classes7.dex */
public class t implements g4 {

    /* renamed from: a */
    public static final s f139929a = new s(null);

    public static void b(uc4 uc4Var, String str, byte[] bArr, boolean z16, boolean z17, int i16) {
        d3 d3VarT3;
        rw3 rw3Var;
        boolean z18;
        if (uc4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.ContactSyncExtension", "unable to parse mod contact", null);
            return;
        }
        String strG = !x8.K0(uc4Var.I1) ? uc4Var.I1 : yy0.j1.g(uc4Var.f411507d);
        String str2 = uc4Var.Z;
        String str3 = str2 == null ? "" : str2;
        if (x8.K0(strG) && x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactSyncExtension", "processModContact user is null user:%s enuser:%s", strG, str3);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "username %s mobileHash %s mobileFullHash %s modContactScene %s ", uc4Var.f411507d, uc4Var.f411538y0, uc4Var.f411513l1, Integer.valueOf(i16));
        d3 d3VarE0 = ((u1) ((i3) rg0.j1.s(i3.class))).fa().e0(strG);
        if (d3VarE0 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "oldContact.getEncryptUsername() :%s %s", d3VarE0.Q0(), Integer.valueOf((int) d3VarE0.f61774x2));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "oldContact is null ", null);
        }
        if (!d3.E4(strG) && d3VarE0 != null && strG.equals(d3VarE0.Q0())) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactSyncExtension", "cat's replace user with stranger  user:%s", strG);
            return;
        }
        if (d3VarE0 == null || (d3VarT3 = d3VarE0.t3()) == null) {
            d3VarT3 = d3VarE0;
            d3VarE0 = null;
        }
        if (d3VarE0 == null) {
            d3VarE0 = new d3(strG);
        }
        d3VarE0.c2(strG);
        d3VarE0.u1(uc4Var.f411506J);
        d3VarE0.setType(uc4Var.f411514m & uc4Var.f411515n);
        d3VarE0.b2(uc4Var.N1 & uc4Var.O1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "processModContactType user:%s cmdMC.BitMask:%s cmdMC.BitVal:%s BitMask2:%s BitValue2:%s, uctTypeIsConv:%s uctUiTypeIsConv:%s uctIsTop:%s isMute:%s", strG, Integer.valueOf(uc4Var.f411514m), Integer.valueOf(uc4Var.f411515n), Long.valueOf(uc4Var.N1), Long.valueOf(uc4Var.O1), Boolean.valueOf(d3VarE0.C2()), Boolean.valueOf(d3VarE0.D2()), Boolean.valueOf(d3VarE0.z2()), Boolean.valueOf(nt0.b2.N(d3VarE0)));
        if (z16 && d3VarT3 != null && ((int) d3VarT3.f61774x2) > 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactSyncExtension", "processModContact bad GETCONTACT can't give the REAL_TYPE (mariohuang), user:%s old:%d get:%d", strG, Integer.valueOf(d3VarT3.getType()), Integer.valueOf(d3VarE0.getType()));
            if ((d3VarE0.getType() & 1) == 0 && (d3VarT3.getType() & 1) == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "processModContact resetNoContact!!", null);
                z18 = true;
            } else {
                z18 = false;
            }
            d3VarE0.setType(d3VarE0.getType() | d3VarT3.getType());
            d3VarE0.b2(d3VarE0.g1() | d3VarT3.g1());
            if (z18) {
                d3VarE0.s3();
            }
        }
        if ("filehelper".equals(strG)) {
            int type = d3VarE0.getType();
            ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
            d3VarE0.setType(type | 1);
        }
        if (!x8.K0(str3)) {
            d3VarE0.P1(str3);
        } else if (d3VarT3 != null && ((int) d3VarT3.f61774x2) > 0) {
            d3VarE0.P1(d3VarT3.Q0());
        }
        d3VarE0.f61774x2 = d3VarT3 == null ? 0L : (int) d3VarT3.f61774x2;
        d3VarE0.U1(yy0.j1.g(uc4Var.f411508e));
        d3VarE0.W1(yy0.j1.g(uc4Var.f411509f));
        d3VarE0.X1(yy0.j1.g(uc4Var.f411510g));
        d3VarE0.g3(uc4Var.f411511h);
        d3VarE0.P2(uc4Var.f411524s);
        d3VarE0.M1(yy0.j1.g(uc4Var.f411530v));
        d3VarE0.M2(uc4Var.f411532w);
        d3VarE0.a3(uc4Var.B);
        d3VarE0.d3(e9.q(uc4Var.S, uc4Var.f411537y, uc4Var.f411540z));
        d3VarE0.h3(uc4Var.A);
        d3VarE0.e2(uc4Var.D);
        d3VarE0.o3(uc4Var.E);
        if (uc4Var.G == 9 && !x8.K0(uc4Var.F1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "fix addContactScene!", null);
            uc4Var.G = 14;
        }
        d3VarE0.j3(uc4Var.G);
        d3VarE0.f2(uc4Var.M);
        d3VarE0.g2(uc4Var.L);
        d3VarE0.Z1(uc4Var.F1);
        d3VarE0.I2(uc4Var.H1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "username:%s nickname:%s SourceExtInfo:%s source:%s ChatroomBusinessType:%s", d3VarE0.h1(), x8.G1(d3VarE0.S0()), d3VarE0.e1(), Integer.valueOf(uc4Var.G), Long.valueOf(uc4Var.H1));
        if (nt0.b2.V(uc4Var.H)) {
            d3VarE0.p3(uc4Var.H);
        }
        if (d3VarE0.J4()) {
            d3VarE0.N2((int) x8.i1());
        }
        if (!TextUtils.isEmpty(str)) {
            d3VarE0.F2(str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "remark (%s -> %s), remarkpyshort:%s, nickname:%s, pyinitial:%s, quanpin:%s", d3VarE0.F0(), yy0.j1.g(uc4Var.f411517p), yy0.j1.g(uc4Var.f411520q), x8.G1(yy0.j1.g(uc4Var.f411508e)), yy0.j1.g(uc4Var.f411509f), yy0.j1.g(uc4Var.f411510g));
        d3VarE0.y1(yy0.j1.g(uc4Var.f411517p));
        d3VarE0.A1(yy0.j1.g(uc4Var.f411522r));
        d3VarE0.C1(yy0.j1.g(uc4Var.f411520q));
        d3VarE0.H1(uc4Var.f411539y1);
        d3VarE0.e3(uc4Var.f411533w1);
        d3VarE0.f3(uc4Var.f411536x1);
        d3VarE0.J1(uc4Var.S1);
        byte[] bArrD = yy0.j1.d(uc4Var.P1);
        if (x8.M0(bArrD)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "ContactExtraInfoBuf is null!", null);
            d3VarE0.R2(null);
        } else {
            j50 j50Var = new j50();
            try {
                j50Var.parseFrom(bArrD);
                d3VarE0.R2(j50Var);
            } catch (IOException unused) {
            }
        }
        if (x8.M0(bArr)) {
            ((u1) ((i3) rg0.j1.s(i3.class))).fa().j(strG);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactSyncExtension", "[processModContact] cmdBuf is null! user:%s", strG);
        } else {
            o3 o3VarFa = ((u1) ((i3) rg0.j1.s(i3.class))).fa();
            o3VarFa.getClass();
            if (x8.K0(strG)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactStorage", "getCmdbuf failed user is null", null);
            } else {
                e3 e3Var = new e3();
                e3Var.field_cmdbuf = bArr;
                e3Var.field_username = strG;
                ((xu4.a0) o3VarFa.f183662d).d("ContactCmdBuf", d4.COL_USERNAME, e3Var.convertTo());
            }
        }
        d3VarE0.K1(uc4Var.f411531v1);
        s4 s4Var = uc4Var.f411519p1;
        if (s4Var != null && (rw3Var = s4Var.f409577d) != null) {
            d3VarE0.X2(rw3Var.f409363e);
            d3VarE0.Y2(uc4Var.f411519p1.f409577d.f409362d);
            d3VarE0.Z2(uc4Var.f411519p1.f409577d.f409364f);
        }
        if ((d3VarT3 == null || d3VarT3.u2() || !d3VarE0.u2()) ? false : true) {
            i.f139882a.a(d3VarT3);
        }
        if (nt0.b2.B(strG)) {
            d3VarE0.V2();
        }
        if (d3VarE0.o2()) {
            d3VarE0.setType(d3VarE0.getType() & (-65));
        }
        String str4 = uc4Var.A1;
        if (!x8.D0(d3VarE0.f248420w1, str4)) {
            d3VarE0.f248420w1 = str4;
            d3VarE0.f248415u = true;
            d3VarE0.n2();
        }
        d3VarE0.f248428z1 = uc4Var.E1;
        d3VarE0.f248415u = true;
        d3VarE0.setFromType(i16);
        Object[] objArr = new Object[24];
        objArr[0] = strG;
        objArr[1] = str3;
        objArr[2] = Integer.valueOf((int) d3VarE0.f61774x2);
        objArr[3] = x8.G1(d3VarE0.S0());
        objArr[4] = d3VarE0.Z0();
        objArr[5] = Integer.valueOf(d3VarE0.L0());
        objArr[6] = Integer.valueOf(d3VarE0.getType());
        objArr[7] = Integer.valueOf(uc4Var.f411514m);
        objArr[8] = Integer.valueOf(uc4Var.f411515n);
        objArr[9] = Long.valueOf(d3VarE0.g1());
        objArr[10] = Long.valueOf(uc4Var.N1);
        objArr[11] = Long.valueOf(uc4Var.O1);
        objArr[12] = Integer.valueOf(d3VarE0.Q);
        objArr[13] = Integer.valueOf(d3VarE0.T);
        objArr[14] = uc4Var.S;
        objArr[15] = uc4Var.f411537y;
        objArr[16] = uc4Var.f411540z;
        objArr[17] = Integer.valueOf(d3VarE0.getSource());
        objArr[18] = d3VarE0.K0();
        objArr[19] = Boolean.valueOf(z16);
        objArr[20] = Boolean.valueOf(uc4Var.f411533w1 == null);
        String str5 = uc4Var.f411533w1;
        objArr[21] = Integer.valueOf(str5 != null ? str5.length() : 0);
        String str6 = uc4Var.f411533w1;
        objArr[22] = str6 != null ? x8.G1(str6) : "";
        objArr[23] = Integer.valueOf(uc4Var.D);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "processModContact:user[%s,%s] id:%d nick:%s pin:%s delflag:%d type:%d [%d,%d] uitype:%d [%d,%d] contype:%d notify:%d region[%s,%s,%s] src:%d LabelIDList:%s fromGetContactService:%b remark_Description:(%s,%s,%s) verifyFlag:%d", objArr);
        d3 d3Var = d3VarE0;
        d3 d3Var2 = d3VarT3;
        String str7 = str3;
        f139929a.R(d3VarE0, d3VarT3, uc4Var, bArr, z17);
        Iterator it = ((zq.e) ((zq.c) zq.g.f(y3.class)).all()).iterator();
        while (it.hasNext()) {
            ((y3) ((zq.q) it.next()).get()).R(d3Var, d3Var2, uc4Var, bArr, z17);
        }
        com.tencent.mm.contact.a.d(d3Var);
        if (x8.K0(str7)) {
            ((u1) ((i3) rg0.j1.s(i3.class))).fa().l0(d3Var);
        } else {
            ((u1) ((i3) rg0.j1.s(i3.class))).fa().p0(str7, d3Var);
        }
        f139929a.X(d3Var, d3Var2, uc4Var, bArr, z17);
        Iterator it5 = ((zq.e) ((zq.c) zq.g.f(y3.class)).all()).iterator();
        while (it5.hasNext()) {
            ((y3) ((zq.q) it5.next()).get()).X(d3Var, d3Var2, uc4Var, bArr, z17);
        }
        if ((d3Var.getType() & 2048) != 0) {
            if (d3Var2 == null || (d3Var2.getType() & 2048) != (d3Var.getType() & 2048)) {
                ((u1) ((i3) rg0.j1.s(i3.class))).ga().U(d3Var.h1());
            }
        } else if (d3Var2 == null || (d3Var2.getType() & 2048) != (d3Var.getType() & 2048)) {
            ((u1) ((i3) rg0.j1.s(i3.class))).ga().X(d3Var.h1());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "operationModSnsBlackContact username:%s isSnsBlackContact:%s", strG, Boolean.valueOf(d3Var.A2()));
    }

    @Override // r53.g4
    public void a(Object obj, b20 b20Var, int i16, byte[] bArr, boolean z16, ml4 ml4Var, j4 j4Var) {
        d3 d3VarN;
        int i17 = b20Var.f395256d;
        if (i17 != 2) {
            if (i17 == 4) {
                j80 j80Var = (j80) new j80().parseFrom(bArr);
                String strG = yy0.j1.g(j80Var.f402159d);
                boolean zE4 = d3.E4(strG);
                i iVar = i.f139882a;
                s sVar = f139929a;
                if (!zE4) {
                    boolean z17 = qy1.d.g().c(new RepairerConfigDelContactDelConv()) == 1;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "processDelContact user:%s isDelContactDelConv:%s", strG, Boolean.valueOf(z17));
                    if (z17) {
                        ((u1) ((i3) rg0.j1.s(i3.class))).ga().k(strG);
                    }
                    d3 d3VarN2 = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(strG, true);
                    sVar.j0(d3VarN2, j80Var);
                    Iterator it = ((zq.e) ((zq.c) zq.g.f(y3.class)).all()).iterator();
                    while (it.hasNext()) {
                        ((y3) ((zq.q) it.next()).get()).j0(d3VarN2, j80Var);
                    }
                    iVar.c(d3VarN2);
                    nt0.b2.D0(strG);
                    l4.b(4, j80Var);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactSyncExtension", "processDelContact user:%s, but not del conv", strG);
                d3 d3VarN3 = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(strG, true);
                sVar.j0(d3VarN3, j80Var);
                Iterator it5 = ((zq.e) ((zq.c) zq.g.f(y3.class)).all()).iterator();
                while (it5.hasNext()) {
                    ((y3) ((zq.q) it5.next()).get()).j0(d3VarN3, j80Var);
                }
                iVar.c(d3VarN3);
                Set set = nt0.b2.f314095a;
                if (!x8.K0(strG) && (d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(strG, true)) != null) {
                    d3VarN.s3();
                    ((u1) ((i3) rg0.j1.s(i3.class))).fa().o0(strG, d3VarN);
                }
                ((nt0.t1) ((ao1.e) bv4.n0.c(ao1.e.class))).aa(strG);
                l4.b(4, j80Var);
                return;
            }
            if (i17 != 17) {
                return;
            }
        }
        uc4 uc4Var = (uc4) new uc4().parseFrom(bArr);
        if (!z16) {
            bArr = null;
        }
        b(uc4Var, "", bArr, false, z16, 0);
    }
}

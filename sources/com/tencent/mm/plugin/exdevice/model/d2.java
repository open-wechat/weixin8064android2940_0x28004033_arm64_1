package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e9;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.fy5;
import wq4.i70;
import wq4.lf;
import wq4.mf;
import wq4.nf;
import wq4.of;
import wq4.pf;
import wq4.rw3;
import wq4.s4;
import wq4.uc4;

/* loaded from: classes7.dex */
public class d2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f93330d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f93331e = null;

    /* renamed from: f */
    public final String[] f93332f;

    public d2(String[] strArr, String str, int i16) {
        this.f93330d = null;
        if (strArr == null) {
            throw new IllegalArgumentException("null == aMac");
        }
        if (strArr.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.NetSceneBatchSearchHardDevice", "0 == aMac.length", null);
            return;
        }
        this.f93332f = strArr;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneBatchSearchHardDevice", "NetSceneBatchSearchHardDevice, %s, list = %d", str, Integer.valueOf(strArr.length));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new nf();
        lVar.f66575b = new of();
        lVar.f66577d = 542;
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchsearchharddevice";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93330d = oVarA;
        nf nfVar = (nf) oVarA.f66620a.f66594a;
        LinkedList linkedList = new LinkedList();
        for (String str2 : strArr) {
            if (str2 != null) {
                mf mfVar = new mf();
                mfVar.f404877d = str2;
                linkedList.add(mfVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneBatchSearchHardDevice", "NetSceneBatchSearchHardDevice, item = %s", str2);
            }
        }
        nfVar.f405622d = linkedList;
        if (!x8.K0(str)) {
            lf lfVar = new lf();
            lfVar.f404015d = str;
            nfVar.f405623e = lfVar;
        }
        if (i16 >= 0) {
            nfVar.f405624f = i16;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93331e = u0Var;
        return dispatch(sVar, this.f93330d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 542;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        String str2;
        rw3 rw3Var;
        com.tencent.mm.protobuf.f fVar;
        String str3 = "MicroMsg.exdevice.NetSceneBatchSearchHardDevice";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneBatchSearchHardDevice", "onGYNetEnd, netId = %d, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        boolean z16 = true;
        String[] strArr = this.f93332f;
        if (strArr != null && strArr.length == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetSceneBatchSearchHardDevice", "device mac is  = %s", strArr[0]);
        }
        Object[] objArr = null;
        if (v0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.NetSceneBatchSearchHardDevice", "null == rr", null);
            return;
        }
        com.tencent.mm.modelbase.o oVar = this.f93330d;
        if (oVar.f66623d != v0Var.getType()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.NetSceneBatchSearchHardDevice", "mReqResp.getType(%d) != rr.getType(%d)", Integer.valueOf(oVar.f66623d), Integer.valueOf(v0Var.getType()));
            return;
        }
        if (i17 == 0 && i18 == 0) {
            Iterator it = ((oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (of) fVar).f406526d.iterator();
            while (it.hasNext()) {
                pf pfVar = (pf) it.next();
                com.tencent.mm.sdk.platformtools.m2.j(str3, "BatchSearchHardDeviceResp, ret = %d, bind ticket = %s, mac = %s, device name = %s", Integer.valueOf(pfVar.f407326d), pfVar.f407327e, pfVar.f407329g, pfVar.f407330h);
                uc4 uc4Var = pfVar.f407328f;
                if (uc4Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e(str3, "null == item.Contact", objArr);
                } else {
                    String strG = yy0.j1.g(uc4Var.f411507d);
                    String str4 = uc4Var.Z;
                    boolean z17 = x8.f182599a;
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (x8.K0(strG) && x8.K0(str4)) {
                        com.tencent.mm.sdk.platformtools.m2.e(str3, "processModContact user is null user:%s enuser:%s", strG, str4);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j(str3, "processModContact : %s", strG);
                        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strG, z16);
                        if (d3VarN == null || !strG.equals(d3VarN.Q0())) {
                            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3(strG);
                            d3Var.u1(uc4Var.f411506J);
                            d3Var.setType(uc4Var.f411515n & uc4Var.f411514m);
                            String str5 = str3;
                            d3Var.b2(uc4Var.O1 & uc4Var.N1);
                            if (!x8.K0(str4)) {
                                d3Var.P1(str4);
                            } else if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
                                d3Var.P1(d3VarN.Q0());
                            }
                            d3Var.f61774x2 = d3VarN == null ? 0L : (int) d3VarN.f61774x2;
                            d3Var.U1(yy0.j1.g(uc4Var.f411508e));
                            d3Var.W1(yy0.j1.g(uc4Var.f411509f));
                            d3Var.X1(yy0.j1.g(uc4Var.f411510g));
                            d3Var.g3(uc4Var.f411511h);
                            d3Var.P2(uc4Var.f411524s);
                            d3Var.M1(yy0.j1.g(uc4Var.f411530v));
                            d3Var.M2(uc4Var.f411532w);
                            d3Var.a3(uc4Var.B);
                            d3Var.d3(e9.q(uc4Var.S, uc4Var.f411537y, uc4Var.f411540z));
                            d3Var.h3(uc4Var.A);
                            d3Var.e2(uc4Var.D);
                            d3Var.o3(uc4Var.E);
                            d3Var.j3(uc4Var.G);
                            d3Var.f2(uc4Var.M);
                            d3Var.g2(uc4Var.L);
                            if (nt0.b2.V(uc4Var.H)) {
                                d3Var.p3(uc4Var.H);
                            }
                            d3Var.N2((int) x8.i1());
                            d3Var.y1(yy0.j1.g(uc4Var.f411517p));
                            d3Var.A1(yy0.j1.g(uc4Var.f411522r));
                            d3Var.C1(yy0.j1.g(uc4Var.f411520q));
                            d3Var.e3(uc4Var.f411533w1);
                            d3Var.f3(uc4Var.f411536x1);
                            if (d3VarN != null) {
                                String str6 = d3VarN.f248412s1;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                String str7 = uc4Var.f411536x1;
                                if (!str6.equals(str7 != null ? str7 : "")) {
                                    w6.h(pv0.o.h().b(strG));
                                }
                            }
                            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().j(strG);
                            if (x8.K0(d3Var.h1())) {
                                str2 = str5;
                                com.tencent.mm.sdk.platformtools.m2.e(str2, "dkinit dealModContactExtInfo failed invalid contact", null);
                            } else {
                                str2 = str5;
                                String strH1 = d3Var.h1();
                                ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
                                com.tencent.mm.modelavatar.q0 q0VarE = com.tencent.mm.modelavatar.g.e(strH1, uc4Var, d3Var);
                                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                                com.tencent.mm.modelavatar.b1.ma().x0(q0VarE);
                                fy5 fy5Var = uc4Var.R;
                                if (!d3Var.h1().endsWith("@chatroom") && fy5Var != null) {
                                    com.tencent.mm.sdk.platformtools.m2.j(str2, "SnsFlag modcontact " + fy5Var.f399500d + " " + uc4Var.f411507d, null);
                                    StringBuilder sb6 = new StringBuilder("SnsBg modcontact ");
                                    sb6.append(fy5Var.f399501e);
                                    com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                                    com.tencent.mm.sdk.platformtools.m2.j(str2, "SnsBgId modcontact " + fy5Var.f399502f, null);
                                    com.tencent.mm.sdk.platformtools.m2.j(str2, "SnsBgId modcontact " + fy5Var.f399503g, null);
                                    if (cw3.q0.c() != null) {
                                        ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).i2(d3Var.h1(), fy5Var);
                                    }
                                }
                                String strS = nt0.w1.s();
                                if (strS != null && !strS.equals(strH1)) {
                                    gl.f1 f1Var = (gl.f1) ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).da(strH1);
                                    f1Var.field_username = strH1;
                                    f1Var.field_brandList = uc4Var.V;
                                    i70 i70Var = uc4Var.W;
                                    if (i70Var != null) {
                                        f1Var.field_brandFlag = i70Var.f401386d;
                                        f1Var.field_brandInfo = i70Var.f401388f;
                                        f1Var.field_brandIconURL = i70Var.f401389g;
                                        f1Var.field_extInfo = i70Var.f401387e;
                                        f1Var.field_attrSyncVersion = null;
                                        f1Var.field_incrementUpdateTime = 0L;
                                    }
                                    yt.t2 t2Var = (yt.t2) f1Var;
                                    if (!((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).ga(t2Var)) {
                                        ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).fa(t2Var);
                                    }
                                    d3Var.G2(f1Var.field_type);
                                }
                            }
                            d3Var.K1(uc4Var.f411531v1);
                            s4 s4Var = uc4Var.f411519p1;
                            if (s4Var != null && (rw3Var = s4Var.f409577d) != null) {
                                d3Var.X2(rw3Var.f409363e);
                                d3Var.Y2(uc4Var.f411519p1.f409577d.f409362d);
                                d3Var.Z2(uc4Var.f411519p1.f409577d.f409364f);
                            }
                            if (nt0.b2.B(strG)) {
                                d3Var.V2();
                            }
                            if (d3Var.o2()) {
                                d3Var.setType(d3Var.getType() & (-65));
                            }
                            if (x8.K0(str4)) {
                                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().l0(d3Var);
                            } else {
                                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().p0(str4, d3Var);
                            }
                            if (d3VarN != null && (d3VarN.getType() & 2048) != (d3Var.getType() & 2048)) {
                                if ((d3Var.getType() & 2048) != 0) {
                                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().U(d3Var.h1());
                                } else {
                                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().X(d3Var.h1());
                                }
                            }
                            str3 = str2;
                            z16 = true;
                            objArr = null;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.s(str3, "cat's replace user with stranger", objArr);
                        }
                    }
                    str2 = str3;
                    str3 = str2;
                    z16 = true;
                    objArr = null;
                }
            }
        }
        this.f93331e.onSceneEnd(i17, i18, str, this);
    }
}

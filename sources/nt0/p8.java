package nt0;

import android.content.SharedPreferences;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import java.util.Iterator;
import java.util.LinkedList;
import tq4.bg;
import tq4.cg;
import tq4.gg;
import tq4.hg;
import tq4.ig;
import tq4.jg;
import tq4.kg;
import tq4.og;
import tq4.pg;
import tq4.vg;
import tq4.wg;
import wq4.gi4;
import wq4.lc0;
import wq4.om;
import wq4.pm;
import wq4.pn3;
import wq4.qe6;
import wq4.sn3;

/* loaded from: classes11.dex */
public class p8 extends com.tencent.mm.modelbase.l1 implements gg {

    /* renamed from: a */
    public final int f314419a;

    /* renamed from: b */
    public final jg f314420b;

    /* renamed from: c */
    public final kg f314421c;

    public p8(int i16) {
        nh5.a.g(null, i16 == 702 || i16 == 701 || i16 == 252 || i16 == 763);
        this.f314419a = i16;
        if (i16 == 702 || i16 == 763) {
            this.f314420b = new bg();
            this.f314421c = new cg();
        } else {
            this.f314420b = new hg();
            this.f314421c = new ig();
        }
    }

    public static int a(com.tencent.mm.network.v0 v0Var) {
        byte[] bArr;
        jg jgVar = (jg) v0Var.getReqObj();
        kg kgVar = (kg) v0Var.getRespObj();
        Integer numValueOf = Integer.valueOf(jgVar.getFuncId());
        Integer numValueOf2 = Integer.valueOf(v0Var.hashCode());
        Integer numValueOf3 = Integer.valueOf(kgVar.f366618g);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "summerauth decodeAndRetriveAccInfo type:%d, hashcode:%d, ret:%d, stack[%s]", numValueOf, numValueOf2, numValueOf3, new com.tencent.mm.sdk.platformtools.c4());
        if (kgVar.f366618g != 0) {
            return kgVar.f366618g;
        }
        qe6 qe6Var = kgVar.f366612a;
        int i16 = qe6Var.f408225d;
        if ((i16 & 1) != 0) {
            wq4.ab abVar = qe6Var.f408226e;
            int i17 = abVar.f394589x;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "decodeAndRetriveAccInfo authResultFlag:%d UpdateFlag:%d ", Integer.valueOf(i17), Integer.valueOf(abVar.f394588w));
            byte[] bArrD = yy0.j1.d(abVar.B);
            byte[] bArrD2 = yy0.j1.d(abVar.C);
            lc0 lc0Var = abVar.f394573e;
            byte[] bArrD3 = yy0.j1.d(abVar.f394574f);
            int i18 = lc0Var.f403947e.f405658d;
            com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArrD3));
            com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArrD));
            com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArrD2));
            byte[] bArrD4 = yy0.j1.d(lc0Var.f403947e);
            byte[] bArr2 = jgVar.f366608a;
            if (com.tencent.mm.sdk.platformtools.x8.M0(bArrD4)) {
                ql3.f.INSTANCE.idkeyStat(148L, 24L, 1L, false);
                bArr = null;
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMReqRespAuth", "summerauth svr ecdh key is null!", null);
            } else {
                int length = bArrD4.length;
                com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArrD4));
                com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArr2));
                PByteArray pByteArray = new PByteArray();
                int iComputerKeyWithAllStr = MMProtocalJni.computerKeyWithAllStr(lc0Var.f403946d, bArrD4, bArr2, pByteArray, 0);
                bArr = pByteArray.value;
                Object[] objArr = new Object[3];
                objArr[0] = Integer.valueOf(iComputerKeyWithAllStr);
                objArr[1] = Integer.valueOf(bArr == null ? -1 : bArr.length);
                objArr[2] = com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArr));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "summerauth ComputerKeyWithAllStr ret:%d, agreedECDHKey len: %d, values:%s", objArr);
            }
            kgVar.f366614c = bArr != null ? bArr : new byte[0];
            if ((i17 & 4) == 0) {
                ql3.f.INSTANCE.idkeyStat(148L, 27L, 1L, false);
                kgVar.a(bArrD3, bArrD, bArrD2);
                kgVar.f366618g = 1;
            } else if (com.tencent.mm.sdk.platformtools.x8.M0(bArr)) {
                ql3.f.INSTANCE.idkeyStat(148L, 26L, 1L, false);
                kgVar.a(new byte[0], bArrD, bArrD2);
                kgVar.f366618g = 2;
            } else {
                byte[] bArrAesDecrypt = MMProtocalJni.aesDecrypt(bArrD3, bArr);
                com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArrD3));
                com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArrAesDecrypt));
                if (com.tencent.mm.sdk.platformtools.x8.M0(bArrAesDecrypt)) {
                    ql3.f.INSTANCE.idkeyStat(148L, 25L, 1L, false);
                    kgVar.a(new byte[0], bArrD, bArrD2);
                    kgVar.f366618g = 2;
                } else {
                    com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArrAesDecrypt));
                    kgVar.a(bArrAesDecrypt, bArrD, bArrD2);
                    kgVar.f366618g = 1;
                }
            }
        } else {
            kgVar.a(new byte[0], new byte[0], new byte[0]);
            kgVar.f366618g = 2;
        }
        if ((i16 & 2) != 0) {
            String str = qe6Var.f408227f.f401230d;
            if ((str == null || str.isEmpty()) && (jgVar instanceof bg)) {
                String str2 = ((bg) jgVar).f366582c;
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMReqRespAuth", "summerauth resp username is nil, replace with req username:%s", str2);
                qe6Var.f408227f.f401230d = str2;
                kgVar.f366613b = str2;
            } else {
                kgVar.f366613b = qe6Var.f408227f.f401230d;
            }
        }
        return kgVar.f366618g;
    }

    public static void c(pm pmVar, gi4 gi4Var, sn3 sn3Var, boolean z16, int i16) {
        LinkedList linkedList;
        vg vgVarB;
        Object[] objArr = new Object[6];
        int i17 = 0;
        objArr[0] = Integer.valueOf(pmVar == null ? -1 : pmVar.f407452d);
        objArr[1] = Integer.valueOf(pmVar == null ? -1 : pmVar.f407453e);
        objArr[2] = Integer.valueOf(sn3Var == null ? -1 : sn3Var.f410042d);
        objArr[3] = Integer.valueOf(gi4Var != null ? gi4Var.f399952h : -1);
        objArr[4] = gi4Var == null ? "null" : gi4Var.f399948d;
        objArr[5] = gi4Var != null ? gi4Var.f399949e : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "dkidc updateMultiIDCInfo iplist[l:%d s:%d] hostList[%d] typing[%d] port[%s] timeout[%s]", objArr);
        if (sn3Var == null || (linkedList = sn3Var.f410043e) == null || linkedList.size() <= 0) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.MMReqRespAuth", "dkidc updateMultiIDCInfo give empty host request! stack:[%s]", new com.tencent.mm.sdk.platformtools.c4());
            return;
        }
        LinkedList linkedList2 = new LinkedList();
        linkedList2.clear();
        if (pmVar != null) {
            Iterator it = pmVar.f407456h.iterator();
            while (it.hasNext()) {
                om omVar = (om) it.next();
                com.tencent.mm.protobuf.g gVar = omVar.f406669g;
                linkedList2.add(new wg(omVar.f406666d, omVar.f406668f.i(), omVar.f406667e, gVar != null ? gVar.i() : ""));
                omVar.f406668f.i();
            }
        }
        String strC = wg.c(linkedList2);
        LinkedList linkedList3 = new LinkedList();
        if (pmVar != null) {
            Iterator it5 = pmVar.f407455g.iterator();
            while (it5.hasNext()) {
                om omVar2 = (om) it5.next();
                com.tencent.mm.protobuf.g gVar2 = omVar2.f406669g;
                linkedList3.add(new wg(omVar2.f406666d, omVar2.f406668f.i(), omVar2.f406667e, gVar2 != null ? gVar2.i() : ""));
                omVar2.f406668f.i();
            }
        }
        String strC2 = wg.c(linkedList3);
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("system_config_prefs", 0);
        sharedPreferences.edit().putString("builtin_short_ips", strC).commit();
        if (gi4Var != null) {
            if (gi4Var.f399952h != 0) {
                rg0.j1.i();
                com.tencent.mm.storage.n2 n2Var = rg0.j1.u().f345454a;
                int i18 = gi4Var.f399952h;
                if (i18 > 60) {
                    i18 = 60;
                }
                n2Var.f(35, Integer.valueOf(i18));
            }
            vgVarB = wg.b(gi4Var.f399948d);
        } else {
            vgVarB = null;
        }
        int size = linkedList.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[linkedList.size()];
        int[] iArr = new int[linkedList.size()];
        Iterator it6 = linkedList.iterator();
        while (it6.hasNext()) {
            pn3 pn3Var = (pn3) it6.next();
            String str = pn3Var.f407528d;
            String str2 = pn3Var.f407529e;
            strArr[i17] = str;
            strArr2[i17] = str2;
            iArr[i17] = pn3Var.f407530f;
            i17++;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && !com.tencent.mm.sdk.platformtools.x8.K0(pn3Var.f407529e) && pn3Var.f407528d.equals("support.weixin.qq.com") && !com.tencent.mm.sdk.platformtools.x8.K0(pn3Var.f407529e)) {
                sharedPreferences.edit().putString("support.weixin.qq.com", pn3Var.f407529e).commit();
            }
        }
        rg0.j1.i();
        com.tencent.mm.network.s sVar = rg0.j1.n().f345592b.f66669d;
        if (size > 0 && sVar != null) {
            sVar.a0(strArr, strArr2, iArr);
        }
        if (sVar != null && vgVarB != null) {
            sVar.Y0(strC, strC2, null, vgVarB.f366682a);
        }
        if (!z16 || sVar == null) {
            return;
        }
        int iU = sVar.U();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "new cert region %d, current region %d", Integer.valueOf(i16), Integer.valueOf(iU));
        if (i16 == 0) {
            sVar.L();
            ql3.f.INSTANCE.idkeyStat(148L, 60L, 1L, false);
        } else {
            if (i16 <= 0 || iU == i16) {
                return;
            }
            sVar.L();
            sVar.T(i16);
            ql3.f.INSTANCE.idkeyStat(148L, 59L, 1L, false);
        }
    }

    public int b() {
        if (rg0.j1.a()) {
            rg0.j1.i();
            return rg0.j1.b().h();
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMReqRespAuth", "dkwt acc NOT Ready , the MMReqRespBase need the uin ???  if u find this log , kick dk. %s", new com.tencent.mm.sdk.platformtools.c4());
        return 0;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f314420b;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f314421c;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return this.f314420b.getFuncId();
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return this.f314420b.a();
    }
}

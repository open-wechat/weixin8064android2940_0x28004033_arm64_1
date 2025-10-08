package com.tencent.mm.modelbase;

import android.content.SharedPreferences;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import nt0.p8;
import nt0.r8;
import tq4.bg;
import tq4.cg;
import tq4.fg;
import tq4.hg;
import tq4.jg;
import tq4.kg;
import tq4.lf;
import tq4.pf;
import wq4.bd;
import wq4.nh5;
import wq4.oz6;
import wq4.pb;
import wq4.qb;
import wq4.r74;
import wq4.rb;
import wq4.s74;
import wq4.sb;
import wq4.t74;
import wq4.ws6;

/* loaded from: classes11.dex */
public class w2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.network.k0 f66731d;

    /* renamed from: e */
    public final /* synthetic */ int f66732e;

    /* renamed from: f */
    public final /* synthetic */ int f66733f;

    /* renamed from: g */
    public final /* synthetic */ y2 f66734g;

    public w2(y2 y2Var, com.tencent.mm.network.k0 k0Var, int i16, int i17) {
        this.f66734g = y2Var;
        this.f66731d = k0Var;
        this.f66732e = i16;
        this.f66733f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        y2 y2Var;
        p8 p8Var;
        p8 p8Var2;
        int i16 = r8.a().getInt("key_auth_update_version", 0);
        int i17 = i16 <= 637665332 ? pf.f366649a ? 252 : 701 : pf.f366649a ? 763 : 702;
        if (i16 == 0) {
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("ticket_prefs", 4);
            if (x8.K0(sharedPreferences.getString("_auth_ticket", ""))) {
                i17 = pf.f366649a ? 763 : 702;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemoteReqResp", "summerauth dealWithAutoAuth revise to autoauth", null);
                ql3.f.INSTANCE.idkeyStat(148L, 50L, 1L, true);
            } else {
                ql3.f.INSTANCE.idkeyStat(148L, 49L, 1L, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemoteReqResp", "summerauth dealWithAutoAuth keep manual as old [%s]", x8.G1(sharedPreferences.getString("_auth_ticket", "")));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemoteReqResp", "summerauth dealWithAutoAuth updateVersion:%d, clientVersion:%d WLOGIN_BUG_VERSION:%d, newAuthType:%d", Integer.valueOf(i16), Integer.valueOf(lf.f366626g), 637665332, Integer.valueOf(i17));
        if (i17 == 252 || i17 == 701) {
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(148L, 48L, 1L, true);
            fVar.idkeyStat(148L, pf.f366649a ? 115L : 116L, 1L, true);
            fVar.idkeyStat(148L, pf.f366650b ? 117L : 118L, 1L, true);
        } else {
            ql3.f fVar2 = ql3.f.INSTANCE;
            fVar2.idkeyStat(148L, pf.f366649a ? 111L : 112L, 1L, true);
            fVar2.idkeyStat(148L, pf.f366650b ? 113L : 114L, 1L, true);
        }
        y2 y2Var2 = this.f66734g;
        int i18 = ((y2Var2.f66742d.getType() == 702 || y2Var2.f66742d.getType() == 701 || y2Var2.f66742d.getType() == 763 || y2Var2.f66742d.getType() == 252) && ((kg) y2Var2.f66742d.getRespObj()).f366618g == 2) ? 1 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemoteReqResp", "summerauth dealWithAutoAuth old type:%d new auth type:%d, reqFlag:%d", Integer.valueOf(y2Var2.f66742d.getType()), Integer.valueOf(i17), Integer.valueOf(i18));
        ((p8) fg.f366597a).getClass();
        p8 p8Var3 = new p8(i17);
        Integer numValueOf = Integer.valueOf(i18);
        Integer numValueOf2 = Integer.valueOf(p8Var3.hashCode());
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "summerauth autoAuthReq authReqFlag:%d, this:%d, stack:%s", numValueOf, numValueOf2, new c4());
        jg jgVar = (jg) p8Var3.getReqObj();
        SharedPreferences sharedPreferencesA = r8.a();
        int i19 = sharedPreferencesA.getInt("key_auth_update_version", 0);
        int i26 = lf.f366626g;
        int i27 = p8Var3.f314419a;
        if (i19 < i26) {
            jgVar.setSceneStatus((i27 == 702 || i27 == 763) ? 12 : 16);
            ql3.f.INSTANCE.idkeyStat(148L, i27 == 702 ? 14L : 13L, 1L, false);
        } else {
            jgVar.setSceneStatus((i27 == 702 || i27 == 763) ? 2 : 1);
        }
        bd bdVar = new bd();
        bdVar.f395459i = i18;
        nh5 nh5Var = new nh5();
        nh5Var.d(new byte[0]);
        bdVar.f395458h = nh5Var;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(new byte[0]);
        bdVar.f395457g = nh5Var2;
        ws6 ws6Var = new ws6();
        bdVar.f395455e = ws6Var;
        ws6Var.f413701e = "";
        ws6Var.f413700d = "";
        ws6Var.f413702f = "";
        oz6 oz6Var = new oz6();
        bdVar.f395456f = oz6Var;
        oz6Var.f406921e = "";
        oz6Var.f406920d = "";
        if (rg0.j1.a()) {
            rg0.j1.i();
            String string = (String) rg0.j1.u().d().l(2, null);
            if (string == null) {
                string = "";
            }
            rg0.j1.i();
            rj.v vVar = new rj.v(x8.j1((Integer) rg0.j1.u().d().l(9, null), 0));
            if (x8.K0(string)) {
                string = vVar.toString();
            }
            String str = string;
            rg0.j1.i();
            y2Var = y2Var2;
            byte[] bArrD = rg0.j1.b().l().d(vVar.longValue(), "", i27 == 252 || i27 == 701);
            Object[] objArr = new Object[4];
            objArr[0] = str;
            objArr[1] = vVar;
            objArr[2] = Integer.valueOf(bArrD == null ? -1 : bArrD.length);
            objArr[3] = bArrD == null ? "null" : x8.G1(x8.j(bArrD));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "summerauth loginbuf username:%s, qq:%s, len:%d, content:[%s]", objArr);
            nh5 nh5Var3 = new nh5();
            if (x8.M0(bArrD)) {
                bArrD = new byte[0];
            }
            nh5Var3.d(bArrD);
            bdVar.f395454d = nh5Var3;
            kg kgVar = p8Var3.f314421c;
            if (i27 == 702 || i27 == 763) {
                bg bgVar = (bg) jgVar;
                cg cgVar = (cg) kgVar;
                pb pbVar = new pb();
                sb sbVar = new sb();
                rb rbVar = bgVar.f366581b;
                rbVar.f408930d = sbVar;
                rbVar.f408931e = pbVar;
                String string2 = sharedPreferencesA.getString("_auth_key", "");
                Object[] objArr2 = new Object[1];
                objArr2[0] = Integer.valueOf(string2 != null ? string2.length() : -1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "summerauths KEY_SP_SUFFIX keyStr[%s]", objArr2);
                byte[] bArrH = x8.h(string2);
                qb qbVar = new qb();
                if (x8.M0(bArrH)) {
                    p8Var = p8Var3;
                    ql3.f.INSTANCE.idkeyStat(148L, 16L, 1L, false);
                    nh5 nh5Var4 = new nh5();
                    nh5Var4.d(new byte[0]);
                    pbVar.f407239e = nh5Var4;
                } else {
                    nh5 nh5Var5 = new nh5();
                    nh5Var5.d(bArrH);
                    pbVar.f407239e = nh5Var5;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "summerauths keyBuf[%s, %s]", Integer.valueOf(nh5Var5.f405660f.f181696a.length), Integer.valueOf(bArrH.length));
                    try {
                        qbVar.parseFrom(bArrH);
                        p8Var = p8Var3;
                    } catch (IOException e16) {
                        ql3.f.INSTANCE.idkeyStat(148L, 15L, 1L, false);
                        p8Var = p8Var3;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMReqRespAuth", e16, "summerauthkey Failed parse autoauthkey buf", new Object[0]);
                    }
                }
                nh5 nh5Var6 = qbVar.f408168d;
                if (nh5Var6 != null) {
                    sbVar.f409762d = nh5Var6;
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMReqRespAuth", "summerauthkey AesEncryptKey [%s][%s]", Integer.valueOf(nh5Var6.f405660f.f181696a.length), x8.j(qbVar.f408168d.f405660f.f181696a));
                } else {
                    ql3.f.INSTANCE.idkeyStat(148L, 17L, 1L, false);
                    nh5 nh5Var7 = new nh5();
                    nh5Var7.d(new byte[0]);
                    sbVar.f409762d = nh5Var7;
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMReqRespAuth", "summerauthkey AesEncryptKey null!", null);
                }
                pbVar.f407238d = bdVar;
                String str2 = com.tencent.mm.sdk.platformtools.a3.f181961b;
                pbVar.f407253v = str2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "aesReq.AndroidPackageName [%s]", str2);
                bgVar.f366582c = str;
                cgVar.f366613b = str;
            } else {
                t74 t74Var = new t74();
                r74 r74Var = new r74();
                s74 s74Var = ((hg) jgVar).f366603b;
                s74Var.f409664d = t74Var;
                s74Var.f409665e = r74Var;
                r74Var.f408829z = 2;
                r74Var.f408810d = bdVar;
                t74Var.f410534f = str;
                rg0.j1.i();
                String str3 = (String) rg0.j1.u().d().l(3, null);
                if (str3 == null) {
                    str3 = "";
                }
                rg0.j1.i();
                String str4 = (String) rg0.j1.u().d().l(19, null);
                if (str4 == null) {
                    str4 = "";
                }
                t74Var.f410535g = str4;
                t74Var.f410536h = str3;
                p8Var = p8Var3;
            }
            p8Var2 = p8Var;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMReqRespAuth", "autoAuthReq build autoauth Req  , failed  acc not ready", null);
            y2Var = y2Var2;
            p8Var2 = null;
        }
        try {
            this.f66731d.Jg(p8Var2 == null ? null : new y2(p8Var2, y2Var.f66746h, null), this.f66732e, this.f66733f, "");
        } catch (RemoteException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteReqResp", "exception:%s", c4.c(e17));
        }
    }
}

package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.LinkedList;
import wq4.bq6;
import wq4.gp6;
import wq4.hp6;
import wq4.nh5;
import wq4.sq6;

/* loaded from: classes13.dex */
public class j3 {

    /* renamed from: a */
    public final g1 f166638a;

    /* renamed from: b */
    public final bq6 f166639b = new bq6();

    /* renamed from: c */
    public hp6 f166640c = null;

    /* renamed from: d */
    public int f166641d = 0;

    public j3(g1 g1Var) {
        this.f166638a = null;
        this.f166638a = g1Var;
    }

    public int a(hp6 hp6Var, boolean z16, int i16) {
        g1 g1Var = this.f166638a;
        if (g1Var.f166478x.f166832q == 0) {
            nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", eo.k.c() + "failed to do voip sync , roomid = 0");
            return 0;
        }
        if (g1Var.F) {
            nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", eo.k.c() + "voip syncing, push to cache...");
            if (hp6Var == null) {
                nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", "failed to pushVoipCmdList , VoipCmdList = null");
                this.f166641d++;
            } else {
                if (this.f166640c == null) {
                    this.f166640c = new hp6();
                }
                for (int i17 = 0; i17 < hp6Var.f400954d; i17++) {
                    this.f166640c.f400955e.add((gp6) hp6Var.f400955e.get(i17));
                }
                hp6 hp6Var2 = this.f166640c;
                hp6Var2.f400954d = hp6Var2.f400955e.size();
            }
            return 0;
        }
        g1Var.F = true;
        if (hp6Var == null) {
            hp6Var = new hp6();
            hp6Var.f400954d = 0;
            hp6Var.f400955e = new LinkedList();
        }
        hp6 hp6Var3 = hp6Var;
        hp6 hp6Var4 = this.f166640c;
        if (hp6Var4 != null && hp6Var4.f400954d > 0) {
            int i18 = 0;
            while (true) {
                hp6 hp6Var5 = this.f166640c;
                if (i18 >= hp6Var5.f400954d) {
                    break;
                }
                hp6Var3.f400955e.add((gp6) hp6Var5.f400955e.get(i18));
                i18++;
            }
            hp6Var3.f400954d = hp6Var3.f400955e.size();
            hp6 hp6Var6 = this.f166640c;
            if (hp6Var6 != null) {
                hp6Var6.f400955e.clear();
                this.f166640c.f400954d = 0;
                this.f166640c = null;
                this.f166641d = 0;
            }
        }
        this.f166641d = 0;
        if (g1Var.C == null) {
            g1Var.C = "".getBytes();
        }
        nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "____doVoipSync, fromjni:" + z16 + ",cmdList:" + hp6Var3.f400954d + ",syncKey.length:" + g1Var.C.length + ",selector:" + i16);
        v2protocal v2protocalVar = g1Var.f166478x;
        ed4.c0 c0Var = new ed4.c0(v2protocalVar.f166832q, hp6Var3, g1Var.C, v2protocalVar.f166841t, i16);
        l1 l1Var = v2protocalVar.Q1;
        l1Var.getClass();
        l1Var.O = System.currentTimeMillis();
        c0Var.O();
        return 0;
    }

    public void b(nh5 nh5Var) {
        byte[] bArrG = nh5Var.f405660f.g();
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            i16 |= (bArrG[i17] & 255) << (i17 * 8);
        }
        nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "voipSync remote status changed, status = " + i16);
        int i18 = i16 & 255;
        g1 g1Var = this.f166638a;
        g1Var.getClass();
        if (8 != i18 && 9 != i18) {
            g1Var.f166475u = i18;
            g1Var.f166473s = i18;
        }
        if (1 == i18 || 3 == i18) {
            g1Var.I(2, true);
            yc4.v.fa().f166574a.f166415v = false;
        }
        yc4.v.fa().H();
        g1Var.f166480z.N(i18);
    }

    public void c(sq6 sq6Var, int i16) {
        nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onStatusChanged:  status:" + sq6Var.f410113e + " dataFlag:" + i16);
        int i17 = sq6Var.f410113e;
        g1 g1Var = this.f166638a;
        if (i17 != 1) {
            if (i17 == 6) {
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onVoipSyncStatus: ACKED");
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onVoipSyncStatus: try use pre-connect");
                g1Var.f166464j = true;
                v2protocal v2protocalVar = g1Var.f166478x;
                l1 l1Var = v2protocalVar.Q1;
                l1Var.getClass();
                l1Var.G = System.currentTimeMillis();
                v2protocalVar.L0 = 1;
                g1Var.J();
                return;
            }
            if (i17 == 8) {
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onVoipSyncStatus: ACK BUSY");
                l1 l1Var2 = g1Var.f166478x.Q1;
                l1Var2.f166665b = 211;
                l1Var2.f166663a = 11;
                l1Var2.f166676m = 12;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11519, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 3);
                g1Var.v(1, 211, "", -1);
                g1Var.H();
                return;
            }
            if (i17 == 2) {
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onVoipSyncStatus...MM_VOIP_SYNC_STATUS_REJECT");
                l1 l1Var3 = g1Var.f166478x.Q1;
                l1Var3.f166663a = 103;
                l1Var3.f166676m = 4;
                l1Var3.f166683t = (int) (System.currentTimeMillis() - g1Var.f166478x.Q1.f166675l);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11519, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 1);
                g1Var.H();
                g1Var.v(4, 0, "", -1);
                return;
            }
            if (i17 == 3) {
                g1Var.f166478x.Q1.f166676m = 5;
                return;
            }
            if (i17 != 4) {
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onStatusChanged: unknow status:" + sq6Var.f410113e);
                return;
            }
            nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onVoipSyncStatus...MM_VOIP_SYNC_STATUS_SHUTDOWN");
            int i18 = g1Var.f166454a;
            v2protocal v2protocalVar2 = g1Var.f166478x;
            if (i18 < 6) {
                v2protocalVar2.Q1.f166677n = 1;
            }
            v2protocalVar2.Q1.f166663a = 110;
            g1Var.v(6, 0, "", -1);
            g1Var.H();
            return;
        }
        if (yc4.v.fa().f166574a.f166416w) {
            g1Var.f166460f = true;
            v2protocal v2protocalVar3 = g1Var.f166478x;
            if (1 == i16) {
                l1 l1Var4 = v2protocalVar3.Q1;
                if (0 == l1Var4.C) {
                    l1Var4.C = System.currentTimeMillis();
                    nd4.d0.c("MicroMsg.VoipDailReport", "accept received timestamp:" + l1Var4.C);
                }
            }
            if (3 == i16) {
                l1 l1Var5 = v2protocalVar3.Q1;
                if (0 == l1Var5.D) {
                    l1Var5.D = System.currentTimeMillis();
                    nd4.d0.c("MicroMsg.VoipDailReport", "sync accept received timestamp:" + l1Var5.D);
                }
            }
            if (4 == i16) {
                v2protocalVar3.Q1.e();
                g1Var.y(2);
            }
            g1Var.f166480z.T();
            e4 e4Var = yc4.v.fa().f166574a.f166418y;
            if (e4Var != null) {
                nd4.d0.c("MicroMsg.Voip.VoipServiceEx", "devincdai: voip reset timecount");
                e4Var.d();
                e4Var.c(60000L, 60000L);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11519, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 2);
        } else {
            if (!g1Var.f166461g || !g1Var.f166464j) {
                return;
            }
            if (4 == i16) {
                g1Var.f166478x.Q1.e();
            }
        }
        nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "zhengxue[DataAccept]onVoipSyncStatus:ACCEPTdata Flag: " + i16);
        g1Var.f166462h = true;
        if (g1Var.f166464j) {
            g1Var.f166464j = false;
            if (g1Var.f166459e) {
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onVoipSyncStatus:ACCEPT, channel already success, pre-connect " + g1Var.f166464j);
                x3.h(new f3(this));
            } else {
                if (g1Var.f166463i) {
                    nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onVoipSyncStatus: accept, channel pre-connect already failed");
                    g1Var.v(1, -9000, "", -1);
                    return;
                }
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onVoipSyncStatus: ACCEPT, pre-connect still connecting...");
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipSyncHandle", "isPreConnect is false", null);
        }
        g1Var.J();
        g1Var.H();
    }
}

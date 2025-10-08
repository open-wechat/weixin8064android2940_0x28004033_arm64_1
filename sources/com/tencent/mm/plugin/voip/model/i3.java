package com.tencent.mm.plugin.voip.model;

import java.io.IOException;
import java.util.LinkedList;
import wq4.ac5;
import wq4.bb0;
import wq4.bc5;
import wq4.bq6;
import wq4.cb0;
import wq4.hq6;
import wq4.lo6;
import wq4.nh5;
import wq4.ns3;
import wq4.x93;

/* loaded from: classes13.dex */
public class i3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ hq6 f166629d;

    /* renamed from: e */
    public final /* synthetic */ j3 f166630e;

    public i3(j3 j3Var, hq6 hq6Var) {
        this.f166630e = j3Var;
        this.f166629d = hq6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.protobuf.g gVar;
        nh5 nh5Var;
        com.tencent.mm.protobuf.g gVar2;
        com.tencent.mm.protobuf.g gVar3;
        nh5 nh5Var2;
        nh5 nh5Var3;
        hq6 hq6Var;
        nh5 nh5Var4;
        lo6 lo6Var;
        bc5 bc5Var;
        nh5 nh5Var5;
        nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "__onMultiRelayData begin");
        try {
            bq6 bq6Var = (bq6) new bq6().parseFrom(this.f166629d.f400976e.f405660f.g());
            hq6 hq6Var2 = bq6Var.f395831d;
            j3 j3Var = this.f166630e;
            if (hq6Var2 != null && (nh5Var5 = hq6Var2.f400976e) != null && nh5Var5.f405660f != null) {
                j3Var.f166639b.f395831d = hq6Var2;
            }
            hq6 hq6Var3 = bq6Var.f395832e;
            nh5 nh5Var6 = hq6Var3.f400976e;
            if (nh5Var6 != null && nh5Var6.f405660f != null) {
                j3Var.f166639b.f395832e = hq6Var3;
            }
            int i16 = bq6Var.f395833f;
            if (i16 != 0) {
                j3Var.f166639b.f395833f = i16;
            }
            lo6 lo6Var2 = bq6Var.f395834g;
            if (lo6Var2 != null && lo6Var2.f404292d != 0) {
                j3Var.f166639b.f395834g = lo6Var2;
            }
            lo6 lo6Var3 = bq6Var.f395835h;
            if (lo6Var3 != null && lo6Var3.f404292d != 0) {
                j3Var.f166639b.f395835h = lo6Var3;
            }
            LinkedList linkedList = bq6Var.L;
            if (linkedList != null && linkedList.size() != 0) {
                bq6 bq6Var2 = j3Var.f166639b;
                bq6Var2.L = bq6Var.L;
                bq6Var2.K = bq6Var.L.size();
            }
            int i17 = bq6Var.f395837m;
            if (i17 != 0) {
                j3Var.f166639b.f395837m = i17;
            }
            int i18 = bq6Var.f395838n;
            if (i18 != 0) {
                j3Var.f166639b.f395838n = i18;
            }
            lo6 lo6Var4 = bq6Var.f395842r;
            if (lo6Var4.f404292d != 0) {
                j3Var.f166639b.f395842r = lo6Var4;
            }
            int i19 = bq6Var.f395843s;
            if (i19 > 0) {
                j3Var.f166639b.f395843s = i19;
            } else {
                j3Var.f166639b.f395843s = 0;
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "zhengxue[LOGIC]:got no ARQstrategy in mrdata");
            }
            int i26 = bq6Var.f395848x;
            if (i26 > 0) {
                j3Var.f166639b.f395848x = i26 - 1;
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "zhengxue[ENCRYPT] got encryptStrategy[" + j3Var.f166639b.f395848x + "] from relaydata");
            } else {
                j3Var.f166639b.f395848x = 1;
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "zhengxue[LOGIC]:got no EncryptStrategy in mrdata");
            }
            int i27 = bq6Var.f395844t;
            if (i27 > 0) {
                bq6 bq6Var3 = j3Var.f166639b;
                bq6Var3.f395844t = i27;
                bq6Var3.f395845u = bq6Var.f395845u;
                bq6Var3.f395846v = bq6Var.f395846v;
                bq6Var3.f395847w = bq6Var.f395847w;
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "zhengxue[LOGIC]:got ARQCacheLen: " + bq6Var.f395844t + ", ARQRttThreshold: " + bq6Var.f395845u + ", ARQUsedRateThreshold: " + bq6Var.f395846v + ", ARQRespRateThreshold: " + bq6Var.f395847w);
            } else {
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "zhengxue[LOGIC]:got no ARQKeyParameters in mrdata");
            }
            int i28 = bq6Var.B;
            if (i28 > 0) {
                j3Var.f166639b.B = i28;
            } else {
                j3Var.f166639b.B = 0;
                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "zhengxue[LOGIC]:got no QosStrategy in mrdata");
            }
            bq6 bq6Var4 = j3Var.f166639b;
            bq6Var4.E = bq6Var.E;
            ns3 ns3Var = bq6Var.G;
            if (ns3Var != null) {
                bq6Var4.G = ns3Var;
            }
            g1 g1Var = j3Var.f166638a;
            v2protocal v2protocalVar = g1Var.f166478x;
            int i29 = v2protocalVar.f166832q;
            if (i29 != 0) {
                long j16 = v2protocalVar.f166841t;
                if (j16 != 0) {
                    hq6 hq6Var4 = bq6Var4.f395831d;
                    if (!((hq6Var4 == null || (nh5Var3 = hq6Var4.f400976e) == null || nh5Var3.f405660f == null || bq6Var4.f395833f == 0 || (hq6Var = bq6Var4.f395832e) == null || (nh5Var4 = hq6Var.f400976e) == null || nh5Var4.f405660f == null || (((lo6Var = bq6Var4.f395834g) == null || lo6Var.f404292d == 0) && ((bc5Var = bq6Var.M) == null || bc5Var.f395451d <= 0))) ? false : true)) {
                        nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "__onMultiRelayData end");
                        return;
                    }
                    bq6Var4.f395830J = bq6Var.f395830J;
                    bq6Var4.I = bq6Var.I;
                    g1Var.O.b(bq6Var.f395830J, bq6Var.I, i29, j16);
                    StringBuilder sb6 = new StringBuilder("multiRelayData recv all, update. RedirectReqThreshold = ");
                    bq6 bq6Var5 = j3Var.f166639b;
                    sb6.append(bq6Var5.E);
                    sb6.append(" BothSideSwitchFlag = ");
                    sb6.append(bq6Var.F);
                    nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", sb6.toString());
                    int i36 = bq6Var5.f395833f;
                    v2protocal v2protocalVar2 = g1Var.f166478x;
                    v2protocalVar2.Q1.f166670g = (byte) 1;
                    v2protocalVar2.A = i36;
                    g1Var.N(bq6Var5.f395831d.f400976e.f405660f.g());
                    nh5 nh5Var7 = bq6Var.f395840p;
                    if (nh5Var7 != null && (gVar3 = nh5Var7.f405660f) != null && (nh5Var2 = bq6Var.C) != null && nh5Var2.f405660f != null) {
                        byte[] bArrG = gVar3.g();
                        int i37 = bq6Var.f395839o;
                        int i38 = bq6Var5.f395848x;
                        byte[] bArrG2 = bq6Var.C.f405660f.g();
                        v2protocal v2protocalVar3 = g1Var.f166478x;
                        v2protocalVar3.f166856y = i37;
                        v2protocalVar3.f166859z = bArrG;
                        v2protocalVar3.f166807h1 = i38;
                        v2protocalVar3.f166810i1 = bArrG2;
                    }
                    if (yc4.v.fa().m() != 0) {
                        g1Var.M(bq6Var5.f395832e.f400976e.f405660f.g());
                    }
                    bc5 bc5Var2 = bq6Var.M;
                    if (bc5Var2 == null || bc5Var2.f395451d == 0) {
                        ac5 ac5Var = new ac5();
                        ac5Var.f394633d = 0;
                        ac5Var.f394634e = "";
                        ac5Var.f394635f = "";
                        ac5Var.f394636g = g1Var.f166478x.f166802g;
                        ac5Var.f394637h = 4;
                        ac5Var.f394638i = 2;
                        ac5Var.f394639m = bq6Var.f395834g;
                        ac5Var.f394640n = bq6Var.f395842r;
                        bc5 bc5Var3 = new bc5();
                        bq6Var.M = bc5Var3;
                        bc5Var3.f395451d = 1;
                        bc5Var3.f395452e = new LinkedList();
                        bq6Var.M.f395452e.add(ac5Var);
                    }
                    cb0 cb0Var = bq6Var.N;
                    if (cb0Var == null || cb0Var.f396288d == 0) {
                        bb0 bb0Var = new bb0();
                        bb0Var.f395414d = 1;
                        bb0Var.f395415e = "";
                        bb0Var.f395416f = "";
                        bb0Var.f395417g = g1Var.f166478x.f166802g;
                        bb0Var.f395418h = 4;
                        bb0Var.f395419i = 2;
                        bb0Var.f395420m = bq6Var.f395835h;
                        bb0Var.f395421n = bq6Var.K;
                        bb0Var.f395422o = bq6Var.L;
                        cb0 cb0Var2 = new cb0();
                        bq6Var.N = cb0Var2;
                        cb0Var2.f396288d = 1;
                        cb0Var2.f396289e = new LinkedList();
                        bq6Var.N.f396289e.add(bb0Var);
                    }
                    nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "relay conn cnt: " + bq6Var.M.f395451d);
                    try {
                        g1Var.f166478x.f166861z1 = bq6Var.M.toByteArray();
                    } catch (Exception unused) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipSyncHandle", "relay conn info to byte array fail..", null);
                    }
                    try {
                        g1Var.f166478x.A1 = bq6Var.N.toByteArray();
                    } catch (Exception unused2) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipSyncHandle", "direct conn info to byte array fail..", null);
                    }
                    try {
                        x93 x93Var = bq6Var.P;
                        if (x93Var.f414123d > 0) {
                            g1Var.f166478x.B1 = x93Var.toByteArray();
                        }
                    } catch (Exception unused3) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipSyncHandle", "nic query info to byte array fail..", null);
                    }
                    nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onMultiRelayData natsvr =" + bq6Var5.K);
                    int i39 = bq6Var5.f395843s;
                    int i46 = bq6Var5.f395844t;
                    int i47 = bq6Var5.f395845u;
                    int i48 = bq6Var5.f395846v;
                    int i49 = bq6Var5.f395847w;
                    v2protocal v2protocalVar4 = g1Var.f166478x;
                    v2protocalVar4.X0 = i39;
                    v2protocalVar4.Y0 = i46;
                    v2protocalVar4.Z0 = i47;
                    v2protocalVar4.f166785a1 = i48;
                    v2protocalVar4.f166789b1 = i49;
                    v2protocalVar4.f166792c1 = bq6Var5.B;
                    int i56 = bq6Var5.f395837m;
                    int i57 = bq6Var5.f395838n;
                    v2protocalVar4.B = i56;
                    v2protocalVar4.C = i57;
                    v2protocalVar4.f166813j1 = bq6Var5.E;
                    v2protocalVar4.f166816k1 = bq6Var.F;
                    nh5 nh5Var8 = bq6Var.H;
                    if (nh5Var8 != null && (gVar2 = nh5Var8.f405660f) != null) {
                        v2protocalVar4.G = gVar2.g();
                    }
                    nh5 nh5Var9 = bq6Var.f395850z;
                    if (nh5Var9 != null && (gVar = nh5Var9.f405660f) != null && (nh5Var = bq6Var.A) != null && nh5Var.f405660f != null) {
                        int i58 = bq6Var.f395849y;
                        byte[] bArrG3 = gVar.g();
                        byte[] bArrG4 = bq6Var.A.f405660f.g();
                        v2protocal v2protocalVar5 = g1Var.f166478x;
                        v2protocalVar5.f166828o1 = i58;
                        v2protocalVar5.f166831p1 = bArrG3;
                        v2protocalVar5.f166834q1 = bArrG4;
                    }
                    ns3 ns3Var2 = bq6Var5.G;
                    v2protocal v2protocalVar6 = g1Var.f166478x;
                    v2protocalVar6.getClass();
                    nd4.d0.a("MicroMsg.Voip", "v2protocal updateJbmBitrateRsSvrParam BitrateFlag : " + ns3Var2.f405962e + " Bitrate: " + ns3Var2.f405963f);
                    v2protocalVar6.field_jbmParamArraySize = 27;
                    v2protocalVar6.field_jbmBitratRsSvrParamArray = new int[]{ns3Var2.f405961d, ns3Var2.f405962e, ns3Var2.f405963f, ns3Var2.f405964g, ns3Var2.f405965h, ns3Var2.f405966i, ns3Var2.f405967m, ns3Var2.f405970p, ns3Var2.f405972q, ns3Var2.f405975t, ns3Var2.f405976u, ns3Var2.f405979x, ns3Var2.f405981y, ns3Var2.B, ns3Var2.C, ns3Var2.F, ns3Var2.G, ns3Var2.f405960J, ns3Var2.K, ns3Var2.N, ns3Var2.P, ns3Var2.S, ns3Var2.T, ns3Var2.W, ns3Var2.X, ns3Var2.f405971p0, ns3Var2.f405980x0};
                    v2protocalVar6.field_jbmParamDoubleArraySize = 20;
                    v2protocalVar6.field_jbmBitratRsSvrParamDoubleArray = new double[]{ns3Var2.f405968n, ns3Var2.f405969o, ns3Var2.f405973r, ns3Var2.f405974s, ns3Var2.f405977v, ns3Var2.f405978w, ns3Var2.f405982z, ns3Var2.A, ns3Var2.D, ns3Var2.E, ns3Var2.H, ns3Var2.I, ns3Var2.L, ns3Var2.M, ns3Var2.Q, ns3Var2.R, ns3Var2.U, ns3Var2.V, ns3Var2.Y, ns3Var2.Z};
                    g1Var.J();
                    nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "__onMultiRelayData end");
                    return;
                }
            }
            nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "not in valid room, __onMultiRelayData end");
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.VoipSyncHandle", e16, "", new Object[0]);
        }
    }
}

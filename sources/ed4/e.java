package ed4;

import com.tencent.mm.plugin.voip.model.g1;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.LinkedList;
import wq4.ac5;
import wq4.bb0;
import wq4.bc5;
import wq4.bq6;
import wq4.cb0;
import wq4.nh5;
import wq4.x93;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bq6 f220543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f220544e;

    public e(f fVar, bq6 bq6Var) {
        this.f220544e = fVar;
        this.f220543d = bq6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.protobuf.g gVar;
        nh5 nh5Var;
        com.tencent.mm.protobuf.g gVar2;
        com.tencent.mm.protobuf.g gVar3;
        nh5 nh5Var2;
        yc4.v.fa().f166574a.B.c(1000L, 1000L);
        f fVar = this.f220544e;
        nd4.d0.c(fVar.f220549d.f220550h, "steve:doublelink timer started!");
        bq6 bq6Var = this.f220543d;
        bc5 bc5Var = bq6Var.M;
        g gVar4 = fVar.f220549d;
        if (bc5Var == null || bc5Var.f395451d == 0) {
            ac5 ac5Var = new ac5();
            ac5Var.f394633d = 0;
            ac5Var.f394634e = "";
            ac5Var.f394635f = "";
            ac5Var.f394636g = gVar4.f220548g.f166478x.f166802g;
            ac5Var.f394637h = 4;
            ac5Var.f394638i = 2;
            ac5Var.f394639m = bq6Var.f395834g;
            ac5Var.f394640n = bq6Var.f395842r;
            bc5 bc5Var2 = new bc5();
            bq6Var.M = bc5Var2;
            bc5Var2.f395451d = 1;
            bc5Var2.f395452e = new LinkedList();
            bq6Var.M.f395452e.add(ac5Var);
        }
        cb0 cb0Var = bq6Var.N;
        if (cb0Var == null || cb0Var.f396288d == 0) {
            bb0 bb0Var = new bb0();
            bb0Var.f395414d = 1;
            bb0Var.f395415e = "";
            bb0Var.f395416f = "";
            bb0Var.f395417g = gVar4.f220548g.f166478x.f166802g;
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
        nd4.d0.c(gVar4.f220550h, "relay conn cnt: " + bq6Var.M.f395451d);
        try {
            gVar4.f220548g.f166478x.f166861z1 = bq6Var.M.toByteArray();
        } catch (Exception unused) {
            m2.e(gVar4.f220550h, "relay conn info to byte array fail..", null);
        }
        try {
            gVar4.f220548g.f166478x.A1 = bq6Var.N.toByteArray();
        } catch (Exception unused2) {
            m2.e(gVar4.f220550h, "direct conn info to byte array fail..", null);
        }
        try {
            x93 x93Var = bq6Var.P;
            if (x93Var.f414123d > 0) {
                gVar4.f220548g.f166478x.B1 = x93Var.toByteArray();
            }
        } catch (Exception unused3) {
            m2.e(gVar4.f220550h, "nic query info to byte array fail..", null);
        }
        com.tencent.mm.protobuf.g gVar5 = bq6Var.f395831d.f400976e.f405660f;
        if (gVar5 != null) {
            gVar4.f220548g.N(gVar5.g());
        } else {
            m2.e(gVar4.f220550h, "multiRelayData.PeerId.Buffer.getBuffer() is null", null);
        }
        nh5 nh5Var3 = bq6Var.f395840p;
        if (nh5Var3 != null && (gVar3 = nh5Var3.f405660f) != null && (nh5Var2 = bq6Var.C) != null && nh5Var2.f405660f != null) {
            g1 g1Var = gVar4.f220548g;
            byte[] bArrG = gVar3.g();
            int i16 = bq6Var.f395839o;
            int i17 = bq6Var.f395848x;
            byte[] bArrG2 = bq6Var.C.f405660f.g();
            v2protocal v2protocalVar = g1Var.f166478x;
            v2protocalVar.f166856y = i16;
            v2protocalVar.f166859z = bArrG;
            v2protocalVar.f166807h1 = i17;
            v2protocalVar.f166810i1 = bArrG2;
        }
        g1 g1Var2 = gVar4.f220548g;
        int i18 = bq6Var.f395843s;
        int i19 = bq6Var.f395844t;
        int i26 = bq6Var.f395845u;
        int i27 = bq6Var.f395846v;
        int i28 = bq6Var.f395847w;
        v2protocal v2protocalVar2 = g1Var2.f166478x;
        v2protocalVar2.X0 = i18;
        v2protocalVar2.Y0 = i19;
        v2protocalVar2.Z0 = i26;
        v2protocalVar2.f166785a1 = i27;
        v2protocalVar2.f166789b1 = i28;
        v2protocalVar2.f166792c1 = bq6Var.B;
        nh5 nh5Var4 = bq6Var.f395850z;
        if (nh5Var4 != null && (nh5Var = bq6Var.A) != null && (gVar2 = nh5Var4.f405660f) != null && nh5Var.f405660f != null) {
            int i29 = bq6Var.f395849y;
            byte[] bArrG3 = gVar2.g();
            byte[] bArrG4 = bq6Var.A.f405660f.g();
            v2protocal v2protocalVar3 = g1Var2.f166478x;
            v2protocalVar3.f166828o1 = i29;
            v2protocalVar3.f166831p1 = bArrG3;
            v2protocalVar3.f166834q1 = bArrG4;
        }
        com.tencent.mm.protobuf.g gVar6 = bq6Var.f395832e.f400976e.f405660f;
        if (gVar6 != null) {
            gVar4.f220548g.M(gVar6.g());
        } else {
            m2.e(gVar4.f220550h, "multiRelayData.CapInfo.Buffer.getBuffer() is null", null);
        }
        g1 g1Var3 = gVar4.f220548g;
        int i36 = bq6Var.E;
        v2protocal v2protocalVar4 = g1Var3.f166478x;
        v2protocalVar4.f166813j1 = i36;
        int i37 = bq6Var.f395837m;
        int i38 = bq6Var.f395838n;
        v2protocalVar4.B = i37;
        v2protocalVar4.C = i38;
        v2protocalVar4.f166816k1 = bq6Var.F;
        nh5 nh5Var5 = bq6Var.H;
        if (nh5Var5 != null && (gVar = nh5Var5.f405660f) != null) {
            v2protocalVar4.G = gVar.g();
        }
        g1 g1Var4 = gVar4.f220548g;
        boolean z16 = g1Var4.f166459e;
        String str = gVar4.f220550h;
        if (z16) {
            nd4.d0.c(str, "channel already success, start talk, pre-connect " + gVar4.f220548g.f166464j);
            x3.h(new d(this));
        } else if (!g1Var4.f166464j) {
            m2.j(str, "isPreConnect is false", null);
        } else {
            if (g1Var4.f166463i) {
                nd4.d0.c(str, "channel pre-connect already failed");
                gVar4.f220548g.v(1, -9000, "", -1);
                return;
            }
            nd4.d0.c(str, "channel pre-connect still connecting...");
        }
        g1 g1Var5 = gVar4.f220548g;
        g1Var5.f166464j = false;
        g1Var5.H();
        gVar4.f220548g.J();
    }
}

package ed4;

import com.tencent.mm.plugin.voip.model.g1;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.ac5;
import wq4.bb0;
import wq4.bc5;
import wq4.bq6;
import wq4.cb0;
import wq4.nh5;
import wq4.x93;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ bq6 f220533d;

    /* renamed from: e */
    public final /* synthetic */ b f220534e;

    public a(b bVar, bq6 bq6Var) {
        this.f220534e = bVar;
        this.f220533d = bq6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        bq6 bq6Var = this.f220533d;
        bc5 bc5Var = bq6Var.M;
        b bVar = this.f220534e;
        if (bc5Var == null || bc5Var.f395451d == 0) {
            ac5 ac5Var = new ac5();
            ac5Var.f394633d = 0;
            ac5Var.f394634e = "";
            ac5Var.f394635f = "";
            ac5Var.f394636g = bVar.f220535d.f220548g.f166478x.f166802g;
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
            bb0Var.f395417g = bVar.f220535d.f220548g.f166478x.f166802g;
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
        c cVar = bVar.f220535d;
        c cVar2 = bVar.f220535d;
        nd4.d0.c(cVar.f220537h, "relay conn cnt: " + bq6Var.M.f395451d);
        try {
            cVar2.f220548g.f166478x.f166861z1 = bq6Var.M.toByteArray();
        } catch (Exception unused) {
            m2.e(cVar2.f220537h, "relay conn info to byte array fail..", null);
        }
        try {
            cVar2.f220548g.f166478x.A1 = bq6Var.N.toByteArray();
        } catch (Exception unused2) {
            m2.e(cVar2.f220537h, "direct conn info to byte array fail..", null);
        }
        try {
            x93 x93Var = bq6Var.P;
            if (x93Var.f414123d > 0) {
                cVar2.f220548g.f166478x.B1 = x93Var.toByteArray();
            }
        } catch (Exception unused3) {
            m2.e(cVar2.f220537h, "nic query info to byte array fail..", null);
        }
        g1 g1Var = cVar2.f220548g;
        int i16 = bq6Var.B;
        v2protocal v2protocalVar = g1Var.f166478x;
        v2protocalVar.f166792c1 = i16;
        v2protocalVar.f166813j1 = bq6Var.E;
        int i17 = bq6Var.f395837m;
        int i18 = bq6Var.f395838n;
        v2protocalVar.B = i17;
        v2protocalVar.C = i18;
        nh5 nh5Var = bq6Var.f395850z;
        if (nh5Var != null && bq6Var.A != null) {
            int i19 = bq6Var.f395849y;
            byte[] bArrG = nh5Var.f405660f.g();
            byte[] bArrG2 = bq6Var.A.f405660f.g();
            v2protocal v2protocalVar2 = g1Var.f166478x;
            v2protocalVar2.f166828o1 = i19;
            v2protocalVar2.f166831p1 = bArrG;
            v2protocalVar2.f166834q1 = bArrG2;
        }
        nd4.d0.c(cVar2.f220537h, "ack success, try connect channel");
        cVar2.f220548g.J();
    }
}

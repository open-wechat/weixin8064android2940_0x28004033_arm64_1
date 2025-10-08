package com.tencent.mm.plugin.voip.model;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public class z2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f166888d;

    public z2(e3 e3Var) {
        this.f166888d = e3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iA;
        this.f166888d.getClass();
        e3.G = (!eo.e0.e() || (iA = (int) wi.h.a()) == -1) ? dh.m.l(com.tencent.mm.sdk.platformtools.a3.f181960a) : iA * 10;
        byte[] bArrArray = ByteBuffer.allocate(4).putInt(e3.G).array();
        this.f166888d.f166394a.f166478x.setJNIAppCmd(3, bArrArray, bArrArray.length);
        v2protocal v2protocalVar = this.f166888d.f166394a.f166478x;
        int i16 = e3.G;
        v2protocalVar.f166845u0 = i16;
        if (i16 <= 350) {
            v2protocalVar.f166854x0++;
        } else if (i16 <= 380) {
            v2protocalVar.f166857y0++;
        } else if (i16 <= 420) {
            v2protocalVar.f166860z0++;
        } else {
            v2protocalVar.A0++;
        }
        e3.H = dh.m.i(com.tencent.mm.sdk.platformtools.a3.f181960a);
        wg.c cVarC = wg.t.k().c();
        if (e3.H > 0) {
            byte[] bArrArray2 = ByteBuffer.allocate(4).putInt(e3.H).array();
            this.f166888d.f166394a.f166478x.setJNIAppCmd(7, bArrArray2, bArrArray2.length);
        }
        int iS = 0;
        if (cVarC.d()) {
            e3.I = 1;
        } else {
            e3.I = 0;
        }
        v2protocal v2protocalVar2 = this.f166888d.f166394a.f166478x;
        v2protocalVar2.H0 = e3.I;
        v2protocalVar2.F0 = e3.H;
        byte[] bArrArray3 = ByteBuffer.allocate(4).putInt(e3.I).array();
        this.f166888d.f166394a.f166478x.setJNIAppCmd(10, bArrArray3, bArrArray3.length);
        boolean zA = nd4.d.a();
        this.f166888d.f166394a.f166478x.J0 = zA ? 1 : 0;
        byte[] bArrArray4 = ByteBuffer.allocate(4).putInt(zA ? 1 : 0).array();
        this.f166888d.f166394a.f166478x.setJNIAppCmd(8, bArrArray4, bArrArray4.length);
        if (pg.d.c()) {
            e3 e3Var = this.f166888d;
            if (e3Var.f166411r != null) {
                if (e3Var.f166412s == 1) {
                    synchronized (e3Var.f166410q) {
                        this.f166888d.f166409p.l();
                        this.f166888d.f166413t = 1;
                    }
                }
                e3 e3Var2 = this.f166888d;
                if (e3Var2.f166412s == 0) {
                    e3Var2.f166409p.F(JiffiesMonitorFeature$JiffiesSnapshot.class);
                    synchronized (this.f166888d.f166410q) {
                        if (this.f166888d.f166409p.E()) {
                            this.f166888d.f166409p.a();
                        }
                        this.f166888d.f166409p.b();
                        this.f166888d.f166409p.I();
                        this.f166888d.f166412s = 1;
                    }
                }
                e3 e3Var3 = this.f166888d;
                if (e3Var3.f166412s == 1 && e3Var3.f166413t == 1) {
                    e3Var3.f166412s = 0;
                    e3Var3.f166413t = 0;
                    yg.c1 c1Var = e3Var3.f166409p;
                    if (c1Var.f436320l != null && (iS = c1Var.s()) >= 0) {
                        byte[] bArrArray5 = ByteBuffer.allocate(4).putInt(iS).array();
                        this.f166888d.f166394a.f166478x.setJNIAppCmd(4, bArrArray5, bArrArray5.length);
                    }
                }
            }
        }
        if (iS > 0) {
            this.f166888d.f166394a.f166478x.B0 = iS;
        }
        v2protocal v2protocalVar3 = this.f166888d.f166394a.f166478x;
        if (v2protocalVar3.f166848v0 == -1) {
            v2protocalVar3.f166848v0 = e3.G;
        }
        if (v2protocalVar3.C0 == 0) {
            v2protocalVar3.C0 = v2protocalVar3.B0;
        }
        if (v2protocalVar3.E0 == 0) {
            v2protocalVar3.E0 = e3.H;
        }
        if (v2protocalVar3.G0 == -1) {
            v2protocalVar3.G0 = e3.I;
        }
        if (v2protocalVar3.I0 == -1) {
            v2protocalVar3.I0 = zA ? 1 : 0;
        }
        int i17 = e3.G;
        if (i17 > v2protocalVar3.f166851w0) {
            v2protocalVar3.f166851w0 = i17;
        }
        if (iS > v2protocalVar3.D0) {
            v2protocalVar3.D0 = iS;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "battery temp %d, cpuLoad %d, batteryQuantity %d, islowpowermode %d, batteryCharge %d", Integer.valueOf(i17), Integer.valueOf(iS), Integer.valueOf(e3.H), Integer.valueOf(zA ? 1 : 0), Integer.valueOf(e3.I));
    }
}

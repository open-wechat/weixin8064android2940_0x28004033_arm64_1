package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import wq4.b20;
import wq4.uu5;
import wq4.vu5;

/* loaded from: classes4.dex */
public class z2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b20 f155045d;

    /* renamed from: e */
    public final /* synthetic */ a3 f155046e;

    public z2(a3 a3Var, b20 b20Var) {
        this.f155046e = a3Var;
        this.f155045d = b20Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        boolean z17;
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$RespHandler$1$2");
        b3 b3Var = this.f155046e.f154262a;
        c3 c3Var = b3Var.f154282c;
        b20 b20Var = this.f155045d;
        com.tencent.mm.sdk.platformtools.q3 q3Var = b3Var.f154281b;
        c3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("processSnsAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        try {
            vu5 vu5Var = (vu5) new vu5().parseFrom(b20Var.f395257e.f405660f.g());
            long j16 = vu5Var.f412866d;
            long j17 = vu5Var.f412867e;
            uu5 uu5Var = vu5Var.f412868f;
            String str = vu5Var.f412870h;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "process action " + uu5Var.f411970h + " " + j16 + " " + str2, null);
            switch (uu5Var.f411970h) {
                case 9:
                    z17 = true;
                    c3Var.O(vu5Var, uu5Var, j16, j17, str2, q3Var);
                    break;
                case 10:
                    z17 = true;
                    c3Var.M(vu5Var, uu5Var, j16, j17, str2, q3Var);
                    break;
                case 11:
                    z17 = true;
                    c3Var.U(vu5Var, uu5Var, j16, j17, str2, q3Var);
                    break;
                case 12:
                    z17 = true;
                    c3Var.N(vu5Var, uu5Var, j16, j17, str2, q3Var);
                    break;
                case 13:
                    z17 = true;
                    c3Var.Q(vu5Var, uu5Var, j16, j17, str2, q3Var);
                    break;
                case 14:
                    z17 = true;
                    c3Var.P(vu5Var, uu5Var, j16, j17, str2, q3Var);
                    break;
                case 15:
                    com.tencent.mm.plugin.sns.storage.p1.b(j16);
                    SnsInfo snsInfoE1 = l4.ic().e1(j16);
                    TimeLineObject timeLine = snsInfoE1.getTimeLine();
                    timeLine.showFlag = 1;
                    snsInfoE1.setTimeLine(timeLine);
                    l4.ic().G4(j16, snsInfoE1);
                    z17 = true;
                    break;
                case 16:
                    c3Var.S(j16, uu5Var.f411981v, vu5Var);
                    z17 = true;
                    break;
                case 17:
                    c3Var.T(j16);
                    z17 = true;
                    break;
                default:
                    z17 = true;
                    c3.R(vu5Var);
                    break;
            }
            synchronized (ug0.k.f372755i) {
                rg0.j1.b().c();
                if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
            }
            ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).W3(j16, kt4.b.f294021d);
            l4.sd().post(new x2(c3Var, !com.tencent.mm.plugin.sns.ui.widget.q2.g(uu5Var.f411980u, 2) ? z17 : false, uu5Var, q3Var));
            SnsMethodCalculate.markEndTimeMs("processSnsAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            z16 = z17;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneNewSyncAlbum", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("processSnsAction", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            z16 = false;
        }
        if (!z16) {
            this.f155046e.f154262a.f154281b.sendEmptyMessage(0);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$RespHandler$1$2");
    }
}

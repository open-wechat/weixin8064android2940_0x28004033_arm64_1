package we3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import com.tencent.tav.coremedia.TimeUtil;
import cs.q0;
import java.util.Iterator;
import nt0.g9;
import oh3.g2;
import qp4.m1;
import wq4.tb;
import wq4.zk0;

/* loaded from: classes7.dex */
public class s extends kf3.a {

    /* renamed from: d, reason: collision with root package name */
    public final i8 f391503d;

    public s(x xVar, i8 i8Var) {
        this.f391503d = i8Var;
    }

    @Override // kf3.a
    public String a() {
        return "C2CFileReceiveTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        String strS;
        String strJ;
        double[] dArrC;
        int i16;
        i8 i8Var;
        double d16;
        i8 i8Var2 = this.f391503d;
        long createTime = i8Var2.getCreateTime();
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        if (createTime <= nVar.f391476m) {
            m2.j("MicroMsg.Priority.PriorityService", "onC2CFileReceive time condition not support %s", m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, i8Var2.getCreateTime() / 1000));
            return;
        }
        n nVar2 = (n) n0.c(n.class);
        nVar2.requireAccountInitialized();
        if (nVar2.f391486w != null) {
            n nVar3 = (n) n0.c(n.class);
            nVar3.requireAccountInitialized();
            nVar3.f391486w.getClass();
            String strV0 = i8Var2.V0();
            if (d3.E4(i8Var2.V0()) && i8Var2.J0() == 0) {
                strJ = g9.u(i8Var2.j());
                strS = g9.s(i8Var2.j());
                boolean z16 = x8.f182599a;
                if (strS == null) {
                    strS = "";
                }
            } else {
                strS = strV0;
                strJ = i8Var2.j();
            }
            rn0.q qVarU = rn0.q.u(strJ);
            if (qVarU == null) {
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileLogic", "appMsgContent is null", null);
                return;
            }
            if (d3.E4(i8Var2.V0()) && i8Var2.J0() == 0) {
                n nVar4 = (n) n0.c(n.class);
                nVar4.requireAccountInitialized();
                dArrC = nVar4.f391481r.c(i8Var2.V0(), "@all");
                n nVar5 = (n) n0.c(n.class);
                nVar5.requireAccountInitialized();
                i16 = nVar5.f391481r.i(i8Var2.V0(), "@all");
            } else {
                n nVar6 = (n) n0.c(n.class);
                nVar6.requireAccountInitialized();
                dArrC = nVar6.f391481r.c(i8Var2.V0(), i8Var2.V0());
                n nVar7 = (n) n0.c(n.class);
                nVar7.requireAccountInitialized();
                i16 = nVar7.f391481r.i(i8Var2.V0(), i8Var2.V0());
            }
            double dMax = Math.max(Math.max(dArrC[0], dArrC[1]), dArrC[2]);
            int i17 = qVarU.f347435i;
            if (i17 == 6) {
                String strValueOf = String.valueOf(i8Var2.getMsgId());
                n nVar8 = (n) n0.c(n.class);
                nVar8.requireAccountInitialized();
                if (nVar8.f391479p.d(strValueOf, i8Var2.P0())) {
                    m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileLogic", "file already exist msg %s %s", Long.valueOf(i8Var2.getMsgId()), Long.valueOf(i8Var2.P0()));
                    return;
                }
                tb tbVar = new tb();
                tbVar.f410629d = strValueOf;
                tbVar.f410630e = i8Var2.V0();
                tbVar.f410631f = strS;
                tbVar.f410632g = 2;
                tbVar.f410633h = i8Var2.getCreateTime();
                tbVar.f410634i = i16 < 2 ? 1 : 0;
                tbVar.f410635m = 1;
                tbVar.f410636n = 0L;
                tbVar.f410637o = i8Var2.P0();
                tbVar.f410638p = qVarU.f347447l;
                tbVar.f410639q = qVarU.f347455n;
                tbVar.f410641s = dMax;
                tbVar.f410642t = 1;
                tbVar.f410643u = qVarU.f347459o;
                com.tencent.mm.pluginsdk.model.app.d dVarO0 = ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).O0(qVarU.f347459o);
                if (dVarO0 != null) {
                    r6 r6Var = new r6(dVarO0.field_fileFullPath);
                    if (r6Var.m() && r6Var.z() == dVarO0.field_totalLen) {
                        tbVar.f410636n = System.currentTimeMillis();
                        tbVar.f410635m = 6;
                    }
                }
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileLogic", "insert auto download file %s %s %s %s %.2f", tbVar.f410630e, x8.g0(tbVar.f410638p), tbVar.f410639q, Integer.valueOf(tbVar.f410634i), Double.valueOf(tbVar.f410641s));
                n nVar9 = (n) n0.c(n.class);
                nVar9.requireAccountInitialized();
                nVar9.f391479p.c(tbVar);
                if (d3.E4(tbVar.f410630e)) {
                    n nVar10 = (n) n0.c(n.class);
                    nVar10.requireAccountInitialized();
                    nVar10.f391481r.k(tbVar.f410630e, "@all");
                }
                n nVar11 = (n) n0.c(n.class);
                nVar11.requireAccountInitialized();
                nVar11.f391481r.k(tbVar.f410630e, tbVar.f410631f);
                bf3.i.d(3, System.currentTimeMillis(), tbVar.f410635m, tbVar);
                return;
            }
            if (i17 == 19) {
                Iterator it = g2.A(qVarU.f347428g0).f409735f.iterator();
                while (it.hasNext()) {
                    zk0 zk0Var = (zk0) it.next();
                    if (zk0Var.I == 8) {
                        String str = zk0Var.T;
                        n nVar12 = (n) n0.c(n.class);
                        nVar12.requireAccountInitialized();
                        d16 = dMax;
                        if (nVar12.f391479p.d(str, i8Var2.P0())) {
                            m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileLogic", "file already exist msg %s %s", str, Long.valueOf(i8Var2.P0()));
                            i8Var = i8Var2;
                        } else {
                            tb tbVar2 = new tb();
                            tbVar2.f410629d = str;
                            tbVar2.f410630e = i8Var2.V0();
                            tbVar2.f410631f = strS;
                            tbVar2.f410632g = 3;
                            tbVar2.f410633h = i8Var2.getCreateTime();
                            tbVar2.f410634i = i16 < 2 ? 1 : 0;
                            tbVar2.f410635m = 1;
                            tbVar2.f410636n = 0L;
                            tbVar2.f410637o = i8Var2.P0();
                            long j16 = zk0Var.R;
                            tbVar2.f410638p = j16;
                            tbVar2.f410639q = zk0Var.K;
                            i8Var = i8Var2;
                            tbVar2.f410641s = d16;
                            tbVar2.f410642t = 1;
                            tbVar2.f410643u = zk0Var.f416107s;
                            m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileLogic", "insert auto download file %s %s %s %s %.2f", tbVar2.f410630e, x8.g0(j16), tbVar2.f410639q, Integer.valueOf(tbVar2.f410634i), Double.valueOf(tbVar2.f410641s));
                            n nVar13 = (n) n0.c(n.class);
                            nVar13.requireAccountInitialized();
                            nVar13.f391479p.c(tbVar2);
                            if (d3.E4(tbVar2.f410630e)) {
                                n nVar14 = (n) n0.c(n.class);
                                nVar14.requireAccountInitialized();
                                nVar14.f391481r.k(tbVar2.f410630e, "@all");
                            }
                            n nVar15 = (n) n0.c(n.class);
                            nVar15.requireAccountInitialized();
                            nVar15.f391481r.k(tbVar2.f410630e, tbVar2.f410631f);
                            bf3.i.d(3, System.currentTimeMillis(), tbVar2.f410635m, tbVar2);
                            i8Var2 = i8Var;
                            dMax = d16;
                        }
                    } else {
                        i8Var = i8Var2;
                        d16 = dMax;
                    }
                    i8Var2 = i8Var;
                    dMax = d16;
                }
            }
        }
    }
}

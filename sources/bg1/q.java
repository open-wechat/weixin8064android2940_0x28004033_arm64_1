package bg1;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hg1.t0;
import rg0.j1;

/* loaded from: classes14.dex */
public class q implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f15465d;

    public q(e eVar) {
        this.f15465d = eVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        e eVar = this.f15465d;
        hg1.i.V(3, eVar.S);
        m2.j("MicroMsg.BackupMoveRecoverServer", "backupmove receive startrequest response.[%d,%d,%s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.BackupMoveRecoverServer", "start request failed, errMsg:" + str, null);
            d.i().e().f444539a = -5;
            boolean z16 = x8.f182599a;
            eVar.D(-5);
            zf1.r.a(zf1.n.f444567i, zf1.p.f444582g, "onSendStartRequestEnd: start request failed, errMsg:" + str);
            return;
        }
        t0 t0Var = (t0) n1Var;
        qg1.r rVar = t0Var.f261439v;
        if (!d.i().f444534b.equals(rVar.f336828d)) {
            m2.e("MicroMsg.BackupMoveRecoverServer", "start response not the same id", null);
            d.i().e().f444539a = -5;
            boolean z17 = x8.f182599a;
            eVar.D(-5);
            zf1.r.a(zf1.n.f444567i, zf1.p.f444582g, "onSendStartRequestEnd: wrong id");
            return;
        }
        d.i().e().f444547i = rVar.f336833i;
        qg1.r rVar2 = t0Var.f261439v;
        qg1.p pVar = rVar2.f336834m;
        eVar.I = pVar.f336813d;
        String str2 = pVar.f336816g;
        if (str2.toLowerCase().contains("ios")) {
            eVar.f15417J = 1;
        } else {
            eVar.f15417J = 2;
        }
        String lowerCase = str2.toLowerCase();
        if (lowerCase.contains("ios")) {
            zf1.o oVar = zf1.o.f444576g;
            zf1.q qVar = zf1.r.f444589a;
            zf1.r.f444590b = oVar;
        } else if (lowerCase.contains(Platform.ANDROID)) {
            zf1.o oVar2 = zf1.o.f444575f;
            zf1.q qVar2 = zf1.r.f444589a;
            zf1.r.f444590b = oVar2;
        } else if (lowerCase.contains("ohos")) {
            zf1.o oVar3 = zf1.o.f444577h;
            zf1.q qVar3 = zf1.r.f444589a;
            zf1.r.f444590b = oVar3;
        } else {
            zf1.o oVar4 = zf1.o.f444574e;
            zf1.q qVar4 = zf1.r.f444589a;
            zf1.r.f444590b = oVar4;
        }
        eVar.f15422h = rVar2.f336830f;
        eVar.f15436y = rVar2.f336832h;
        m2.j("MicroMsg.BackupMoveRecoverServer", "move recover backupMoveDevice[%d], totalCount[%d], totalSize[%d kb], and wait old mobile's pushData", Integer.valueOf(eVar.f15417J), Long.valueOf(rVar2.f336829e), Long.valueOf(rVar2.f336830f / 1024));
        if (eVar.B && eVar.A) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, (eVar.f15437z || eVar.f15436y == 1) ? 66 : 65, 1L, false);
        }
        if (rVar2.f336835n == 3) {
            eVar.C = true;
            m2.j("MicroMsg.BackupMoveRecoverServer", "isQuickBackup!!!", null);
        } else {
            eVar.C = false;
        }
        PLong pLong = new PLong();
        PLong pLong2 = new PLong();
        j1.i();
        zf1.l.e(0L, pLong, pLong2, j1.u().e());
        long j16 = eVar.f15422h;
        long j17 = j16 + ((long) (((double) j16) * 0.1d <= 5.24288E8d ? j16 * 0.1d : 5.24288E8d));
        eVar.T = j17;
        long j18 = pLong2.value;
        if (j18 >= j17) {
            eVar.f15433v = System.currentTimeMillis();
            hg1.i.a0();
            return;
        }
        zf1.r.b(zf1.n.f444567i, zf1.p.f444582g, "onSendStartRequestEnd: space not enough", 0L, 0L, j16, j18);
        m2.e("MicroMsg.BackupMoveRecoverServer", "startRequestNotify Not Enough Space:%d < dataSize:%d, dataSize:%d", Long.valueOf(pLong2.value), Long.valueOf(j17), Long.valueOf(eVar.f15422h));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11787, 5);
        d.i().h().e();
        d.i().e().f444539a = -13;
        boolean z18 = x8.f182599a;
        eVar.D(-13);
        g0Var.idkeyStat(485L, 5L, 1L, false);
    }
}

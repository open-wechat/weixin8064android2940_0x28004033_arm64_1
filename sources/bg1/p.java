package bg1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rd5.t0;

/* loaded from: classes14.dex */
public class p implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f15464d;

    public p(e eVar) {
        this.f15464d = eVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        e.Y = true;
        zf1.n nVar = zf1.n.f444565g;
        zf1.p pVar = zf1.p.f444581f;
        zf1.r.a(nVar, pVar, "connect success");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(485L, 42L, 1L, false);
        g0Var.c(11787, 0);
        hg1.i.V(1, this.f15464d.R);
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.BackupMoveRecoverServer", "onBackupAuthEnd auth failed", null);
            zf1.r.a(zf1.n.f444566h, zf1.p.f444582g, "OnHandShake: auth failed");
            d.i().e().f444539a = -5;
            boolean z16 = x8.f182599a;
            this.f15464d.D(-5);
            this.f15464d.c(11789, 3);
            return;
        }
        m2.j("MicroMsg.BackupMoveRecoverServer", "onBackupAuthEnd auth success", null);
        hg1.a aVar = (hg1.a) n1Var;
        int i18 = aVar.f261305v.f336886h;
        if (i18 < 3) {
            m2.j("MicroMsg.BackupMoveRecoverServer", "onBackupAuthEnd start old move, version:%d", Integer.valueOf(i18));
            g0Var.idkeyStat(485L, 104L, 1L, false);
            d.i().e().f444539a = -12;
            boolean z17 = x8.f182599a;
            this.f15464d.D(-12);
            zf1.r.a(zf1.n.f444566h, zf1.p.f444582g, "OnHandShake: version conflict");
            return;
        }
        zf1.r.f444592d = i18;
        zf1.r.a(zf1.n.f444566h, pVar, "OnHandshake success");
        qg1.z zVar = aVar.f261305v;
        int i19 = zVar.f336887i;
        this.f15464d.A = (zVar.f336888m & 1) != 0;
        m2.j("MicroMsg.BackupMoveRecoverServer", "onBackupAuthEnd start new move, version:%d, type:%d, isServerSupportKv:%b", Integer.valueOf(zVar.f336886h), Integer.valueOf(i19), Boolean.valueOf(this.f15464d.A));
        if (i19 != 1) {
            if (this.f15464d.h()) {
                this.f15464d.F = 3;
            } else {
                this.f15464d.F = 1;
            }
            this.f15464d.D = false;
            m2.j("MicroMsg.BackupMoveRecoverServer", "onBackupAuthEnd is Normal move.", null);
            ((t0) t0.f344539d).g(new o(this));
            return;
        }
        if (!this.f15464d.h()) {
            this.f15464d.D = false;
            m2.j("MicroMsg.BackupMoveRecoverServer", "onBackupAuthEnd is Normal move.", null);
            this.f15464d.F = 2;
            ((t0) t0.f344539d).g(new n(this));
            return;
        }
        this.f15464d.D = true;
        m2.j("MicroMsg.BackupMoveRecoverServer", "onBackupAuthEnd is Resume Move!!!.", null);
        e eVar = this.f15464d;
        eVar.F = 4;
        e.b(eVar);
    }
}

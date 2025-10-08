package bg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hg1.r0;

/* loaded from: classes14.dex */
public class h implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f15454a;

    public h(e eVar) {
        this.f15454a = eVar;
    }

    @Override // hg1.r0
    public void a() {
        zf1.g gVarE = d.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        this.f15454a.D(gVarE.f444539a);
    }

    @Override // hg1.r0
    public void b(int i16) {
        zf1.g gVarE = d.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        int i17 = gVarE.f444539a;
        e eVar = this.f15454a;
        if (i16 == 1) {
            if (i17 == 23) {
                m2.j("MicroMsg.BackupMoveRecoverServer", "speedCallback is weak connect now.", null);
                d.i().e().f444539a = 4;
                eVar.D(4);
                eVar.c(11789, 8);
                return;
            }
            return;
        }
        if (i16 == 0 && i17 == 4) {
            m2.j("MicroMsg.BackupMoveRecoverServer", "speedCallback is normal speed now.", null);
            d.i().e().f444539a = 23;
            eVar.D(23);
            eVar.c(11789, 9);
        }
    }

    @Override // hg1.r0
    public void c() {
        zf1.g gVarE = d.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        int i16 = gVarE.f444539a;
        m2.e("MicroMsg.BackupMoveRecoverServer", "speedOverTime callback, backupState[%d]", Integer.valueOf(i16));
        if (i16 == 23 || i16 == 4) {
            e eVar = this.f15454a;
            eVar.e(true, false, -4);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 43L, 1L, false);
            eVar.c(11789, 4);
            d.i().h().e();
        }
    }
}

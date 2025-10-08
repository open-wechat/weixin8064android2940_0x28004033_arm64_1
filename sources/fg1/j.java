package fg1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hg1.r0;

/* loaded from: classes14.dex */
public class j implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f229003a;

    public j(d dVar) {
        this.f229003a = dVar;
    }

    @Override // hg1.r0
    public void a() {
        int i16 = c.i().j().f228972a;
        if (1 == i16 || 3 == i16) {
            c0 c0VarL = c.i().l();
            zf1.g gVarE = c.i().e();
            gVarE.getClass();
            boolean z16 = x8.f182599a;
            c0VarL.g(gVarE.f444539a);
            return;
        }
        if (2 == i16 || 4 == i16) {
            t tVarK = c.i().k();
            zf1.g gVarE2 = c.i().e();
            gVarE2.getClass();
            boolean z17 = x8.f182599a;
            tVarK.D(gVarE2.f444539a);
        }
    }

    @Override // hg1.r0
    public void b(int i16) {
        zf1.g gVarE = c.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        int i17 = gVarE.f444539a;
        d dVar = this.f229003a;
        if (i16 == 1) {
            int i18 = dVar.f228972a;
            if ((1 == i18 || 3 == i18) && i17 == 14) {
                m2.j("MicroMsg.BackupPcProcessMgr", "speedCallback is weak connect now.", null);
                c.i().e().f444539a = 4;
                c.i().l().g(4);
                return;
            } else {
                if ((2 == i18 || 4 == i18) && i17 == 23) {
                    m2.j("MicroMsg.BackupPcProcessMgr", "speedCallback is weak connect now.", null);
                    c.i().e().f444539a = 4;
                    c.i().k().D(4);
                    return;
                }
                return;
            }
        }
        if (i16 == 0 && i17 == 4) {
            m2.j("MicroMsg.BackupPcProcessMgr", "speedCallback is normal speed now.", null);
            int i19 = dVar.f228972a;
            if (1 == i19 || 3 == i19) {
                c.i().e().f444539a = 14;
                c.i().l().g(14);
            } else if (2 == i19 || 4 == i19) {
                c.i().e().f444539a = 23;
                c.i().k().D(23);
            }
        }
    }

    @Override // hg1.r0
    public void c() {
        zf1.g gVarE = c.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        int i16 = gVarE.f444539a;
        m2.e("MicroMsg.BackupPcProcessMgr", "speedOverTime callback, backupState[%d]", Integer.valueOf(i16));
        int i17 = c.i().j().f228972a;
        if ((1 == i17 || 3 == i17) && (i16 == 14 || i16 == 4)) {
            c.i().h().e();
            c.i().l().e(true);
            g0.INSTANCE.idkeyStat(400L, 9L, 1L, false);
            c.i().l().d(13737, 18);
            c.i().e().f444539a = -4;
            c.i().l().g(-4);
            return;
        }
        if (2 == i17 || 4 == i17) {
            if (i16 == 23 || i16 == 4) {
                c.i().h().e();
                c.i().k().b(true, false, -4);
                g0.INSTANCE.idkeyStat(400L, 17L, 1L, false);
                c.i().k().a(13737, 18);
            }
        }
    }
}

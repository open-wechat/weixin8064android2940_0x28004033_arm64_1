package fg1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class f implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f228997d;

    public f(d dVar) {
        this.f228997d = dVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        StringBuilder sb6 = new StringBuilder("onBackupAuthEnd onSceneEnd, isNewBackup = ");
        d dVar = this.f228997d;
        sb6.append(dVar.f228987p);
        m2.j("MicroMsg.BackupPcProcessMgr", sb6.toString(), null);
        if (dVar.f228987p) {
            rg1.b.f345612a.b(0, 0, "", 0L, 0L, 0);
        }
        dVar.f228979h = true;
        rg1.d.a("Status", 0);
        dVar.f228982k.d();
        g0 g0Var = g0.INSTANCE;
        g0Var.c(13736, 0, dVar.f228973b, zf1.l.A(a3.f181960a), 0, Integer.valueOf(c.i().j().f228986o));
        hg1.i.V(1, dVar.f228988q);
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.BackupPcProcessMgr", "onBackupAuthEnd auth failed, errType[%d], errCode[%d], errMsg[%s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
            if (i17 == -3) {
                g0Var.idkeyStat(400L, 115L, 1L, false);
            } else if (i17 != -1) {
                g0Var.idkeyStat(400L, 116L, 1L, false);
            } else {
                g0Var.idkeyStat(400L, 114L, 1L, false);
            }
            g0Var.c(13737, 1, 0, 0, 0, Integer.valueOf(dVar.f228986o));
            c.i().e().f444539a = -5;
            boolean z16 = x8.f182599a;
            c.i().l().g(-5);
            return;
        }
        hg1.a aVar = (hg1.a) n1Var;
        int i18 = aVar.f261305v.f336888m;
        boolean z17 = (i18 & 2) != 0;
        boolean z18 = (i18 & 4) != 0;
        boolean z19 = (i18 & 8) != 0;
        m2.j("MicroMsg.BackupPcProcessMgr", "onBackupAuthEnd auth success, pcSupportTimeSelect[%b], pcSupportQuickBackup[%b], pcSupportReconnect[%b]", Boolean.valueOf(z17), Boolean.valueOf(z18), Boolean.valueOf(z19));
        if (z19) {
            com.tencent.mm.protobuf.g gVar = aVar.f261305v.f336889n;
            if (gVar == null) {
                gVar = null;
            }
            if (gVar != null) {
                dVar.f228984m = false;
                dVar.f228985n = gVar;
            } else {
                m2.e("MicroMsg.BackupPcProcessMgr", "onBackupAuthEnd pcSupportReconnect but token is null!", null);
                dVar.f228984m = false;
                dVar.f228985n = null;
            }
        } else {
            dVar.f228984m = false;
            dVar.f228985n = null;
        }
        c.i().l().getClass();
        c.i().l().getClass();
    }
}

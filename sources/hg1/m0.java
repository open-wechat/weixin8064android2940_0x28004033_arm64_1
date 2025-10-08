package hg1;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class m0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f261395d;

    public m0(o0 o0Var) {
        this.f261395d = o0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        o0 o0Var = this.f261395d;
        if (o0Var.f261402c) {
            m2.e("MicroMsg.BackupReconnectHandler", "backupReconnectTimeHandler stopped is true, index[%d]", Integer.valueOf(o0.f261399f));
            o0Var.f261401b = 0;
            return false;
        }
        m2.j("MicroMsg.BackupReconnectHandler", "backupReconnectTimeHandler start reconnect, index[%d]", Integer.valueOf(o0.f261399f));
        if (o0.f261399f < o0Var.f261400a.length) {
            fg1.k kVar = (fg1.k) o0Var.f261403d;
            kVar.getClass();
            m2.j("MicroMsg.BackupPcProcessMgr", "reconnectCallback callback to reconnect", null);
            zf1.g gVarE = fg1.c.i().e();
            gVarE.getClass();
            boolean z16 = x8.f182599a;
            if (gVarE.f444539a != 5) {
                fg1.c.i().e().f444539a = 5;
                int i16 = fg1.c.i().j().f228972a;
                if (1 == i16 || 3 == i16) {
                    fg1.c.i().l().g(5);
                } else if (2 == i16 || 4 == i16) {
                    fg1.c.i().k().D(5);
                }
            }
            kVar.f229004a.e(9);
            e4 e4Var = o0Var.f261404e;
            long j16 = o0Var.f261400a[o0.f261399f];
            e4Var.c(j16, j16);
            o0.f261399f++;
        } else {
            o0Var.f261402c = true;
            o0Var.f261401b = 0;
            int i17 = ((fg1.k) o0Var.f261403d).f229004a.f228972a;
            m2.j("MicroMsg.BackupPcProcessMgr", "reconnectCallback reconnectFail, commandMode[%d]", Integer.valueOf(i17));
            if (1 == i17 || 3 == i17) {
                fg1.c.i().l();
                fg1.c0.f228958n = true;
                fg1.c.i().l().e(true);
                fg1.c.i().h().e();
                fg1.c.i().e().f444539a = -4;
                boolean z17 = x8.f182599a;
                fg1.c.i().l().g(-4);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 9L, 1L, false);
                fg1.c.i().l().d(13737, 3);
            } else if (2 == i17 || 4 == i17) {
                fg1.c.i().k();
                fg1.t.f229017w = true;
                fg1.c.i().k().b(true, false, -4);
                fg1.c.i().h().e();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 17L, 1L, false);
                fg1.c.i().k().a(13737, 3);
            }
        }
        return false;
    }
}

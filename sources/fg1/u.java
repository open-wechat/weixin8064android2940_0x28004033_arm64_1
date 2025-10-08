package fg1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import hg1.p0;
import hg1.t0;
import nt0.n8;

/* loaded from: classes14.dex */
public class u implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f229035d;

    public u(c0 c0Var) {
        this.f229035d = c0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        c0 c0Var = this.f229035d;
        hg1.i.V(3, c0Var.f228967h);
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.BackupPcServer", "onSendStartRequestEnd receive startResp failed, errType[%d], errCode[%d], errMsg[%s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
            g0.INSTANCE.idkeyStat(400L, 117L, 1L, false);
            c.i().e().f444539a = -5;
            boolean z16 = x8.f182599a;
            c0Var.g(-5);
            return;
        }
        hg1.i.f261357p.f261430i = c.i().m().g();
        m2.j("MicroMsg.BackupPcServer", "onSendStartRequestEnd receive startResp success, errMsg[%s]", str);
        qg1.r rVar = ((t0) n1Var).f261439v;
        if (!c.i().f444534b.equals(rVar.f336828d)) {
            m2.e("MicroMsg.BackupPcServer", "onSendStartRequestEnd startResp not the same id", null);
            g0.INSTANCE.idkeyStat(400L, 118L, 1L, false);
            c.i().e().f444539a = -5;
            boolean z17 = x8.f182599a;
            c0Var.g(-5);
            return;
        }
        zf1.g gVarE = c.i().e();
        long j16 = rVar.f336833i;
        gVarE.f444547i = j16;
        m2.j("MicroMsg.BackupPcServer", "onSendStartRequestEnd startResp BigDataSize[%d]", Long.valueOf(j16));
        n8.b().q().x(y2.USERINFO_BACKUP_OLD_RECORDS_BOOLEAN, Boolean.FALSE);
        hg1.i.a0();
        hg1.i.L(11, c0Var.f228968i);
        p0 p0Var = new p0(c0Var.f228960a, c0Var.f228965f, c0Var.f228966g);
        m2.j("MicroMsg.BackupPcServer", "backupPcSendRequestSession, chooseConvNames size[%d]", Integer.valueOf(c0Var.f228960a.size()));
        p0Var.P();
    }
}

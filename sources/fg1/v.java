package fg1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hg1.p0;
import java.util.LinkedList;

/* loaded from: classes14.dex */
public class v implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f229036d;

    public v(c0 c0Var) {
        this.f229036d = c0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        c0 c0Var = this.f229036d;
        hg1.i.V(11, c0Var.f228968i);
        if (i16 == 0 && i17 == 0) {
            qg1.m mVar = ((p0) n1Var).f261411v;
            LinkedList linkedListR = zf1.l.r(mVar.f336806d, mVar.f336807e);
            m2.j("MicroMsg.BackupPcServer", "requestSessionSceneEnd receive requestsessionResp, backupSessionList size[%d], sIsMigrate = %b", Integer.valueOf(linkedListR.size()), Boolean.valueOf(c0.f228959o));
            c0Var.f228962c.d(linkedListR, c.i().j().f228986o, c0.f228956l, c0.f228959o);
            return;
        }
        m2.e("MicroMsg.BackupPcServer", "requestSessionSceneEnd sessionName or timeInterval null or request session resp number error, errType[%d], errCode[%d], errMsg[%s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
        g0.INSTANCE.idkeyStat(400L, 119L, 1L, false);
        c0Var.e(false);
        c.i().e().f444539a = -5;
        boolean z16 = x8.f182599a;
        c0Var.g(-5);
    }
}

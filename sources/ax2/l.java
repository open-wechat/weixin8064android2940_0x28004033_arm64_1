package ax2;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import wq4.a8;
import wq4.fz2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lax2/l;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-generic-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class l implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        byte[] byteArray;
        Bundle bundle = (Bundle) obj;
        if (bundle != null && (byteArray = bundle.getByteArray("finderReportAppProcessEvent")) != null) {
            a8 a8Var = new a8();
            a8Var.parseFrom(byteArray);
            m2.j("MicroMsg.FinderStayTimeMonitor", "CallMainProcess " + a8Var.f394518g + " infoList = " + a8Var.f394519h.size(), null);
            if (a8Var.f394518g) {
                m mVar = m.f10256a;
                fz2 activityRecord = a8Var.f394516e;
                kotlin.jvm.internal.o.f(activityRecord, "activityRecord");
                mVar.p(activityRecord, a8Var.f394517f);
            } else {
                m mVar2 = m.f10256a;
                fz2 activityRecord2 = a8Var.f394516e;
                kotlin.jvm.internal.o.f(activityRecord2, "activityRecord");
                long j16 = a8Var.f394517f;
                String processName = a8Var.f394515d;
                kotlin.jvm.internal.o.f(processName, "processName");
                mVar2.q(activityRecord2, j16, processName);
            }
        }
        return new IPCVoid();
    }
}

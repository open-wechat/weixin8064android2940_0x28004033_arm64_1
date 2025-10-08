package om3;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lom3/b;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes9.dex */
public final class b implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        Bundle bundle2 = new Bundle();
        com.tencent.mm.network.s sVar = j1.d().f66669d;
        int i16 = bundle != null ? bundle.getInt("taskid", -1) : -1;
        String string = bundle != null ? bundle.getString("handshke") : null;
        if (sVar != null && bundle != null && string != null && i16 != -1) {
            pm3.c cVar = new pm3.c();
            cVar.M(pm3.c.f328895f.b(string));
            cVar.doScene(sVar, new a(bundle2, i16, rVar));
        } else {
            m2.s("MicroMsg.Rtos.IPCBuildDeviceSecureChannel", "dispatcher null", null);
            qx2.e.c(bundle2, "code", -1);
            qx2.e.c(bundle2, "taskid", i16);
            if (rVar != null) {
                rVar.a(bundle2);
            }
        }
    }
}

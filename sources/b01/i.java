package b01;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes.dex */
public final class i implements zz0.h {
    @Override // at4.a
    public void onChanged(Object obj) {
        zz0.c data = (zz0.c) obj;
        o.g(data, "data");
        if (data.f448312a == zz0.b.f448309d) {
            int i16 = data.f448313b;
            String customInfo = data.f448314c;
            o.g(customInfo, "customInfo");
            String ticket = data.f448315d;
            o.g(ticket, "ticket");
            String policyList = data.f448316e;
            o.g(policyList, "policyList");
            LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
            if (lifecycleScope != null) {
                us4.i.d(lifecycleScope, null, new a01.c(i16, customInfo, ticket, policyList, "AgreeEvent", null), 1, null);
            }
            a01.d dVar = a01.e.f56d;
            if (dVar != null) {
                m2.j("MicroMsg.Account.AccountComplianceReceiver", "currentObj: " + dVar.f50c + ' ' + dVar.f48a, null);
                if (o.b(ticket, dVar.f50c)) {
                    a01.e.f56d = null;
                }
            }
        }
    }
}

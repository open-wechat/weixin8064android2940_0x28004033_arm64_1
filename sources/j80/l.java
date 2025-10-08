package j80;

import com.tencent.mm.autogen.events.GetNewContactEvent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import dl.hg;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes.dex */
public final class l extends com.tencent.mm.sdk.event.n {
    public l() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetNewContactEvent event = (GetNewContactEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!j1.a()) {
            return false;
        }
        hg hgVar = event.f51752g;
        a.f278490a = hgVar.f213032a;
        ArrayList arrayListA = com.tencent.mm.contact.b.a(hgVar.f213033b);
        if (arrayListA == null || arrayListA.size() <= 0) {
            return false;
        }
        pv0.l lVar = pv0.n.f331080a;
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        kotlin.jvm.internal.o.d(lifecycleScope);
        lVar.b(arrayListA, lifecycleScope, new k());
        return false;
    }
}

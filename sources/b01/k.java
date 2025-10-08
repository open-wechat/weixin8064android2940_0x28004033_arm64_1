package b01;

import com.tencent.mm.autogen.events.WebViewUIDestroyEvent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes.dex */
public final class k extends n {
    public k() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WebViewUIDestroyEvent event = (WebViewUIDestroyEvent) iEvent;
        o.g(event, "event");
        a01.d dVar = a01.e.f56d;
        if (dVar == null) {
            return false;
        }
        String str = dVar.f50c;
        String str2 = str == null ? "" : str;
        String str3 = str == null ? "" : str;
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new a01.c(0, "", str2, str3, "Destroy", null), 1, null);
        }
        a01.e.f56d = null;
        return false;
    }
}

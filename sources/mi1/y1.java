package mi1;

import android.app.Application;
import android.content.Context;
import com.tencent.mm.autogen.events.OnStartPageLifecycleMonitorEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public final class y1 extends com.tencent.mm.sdk.event.n {
    public y1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnStartPageLifecycleMonitorEvent event = (OnStartPageLifecycleMonitorEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!a3.q() && !a3.m()) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (oi1.b.f319947b == null) {
            Context applicationContext = context.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                oi1.a aVar = new oi1.a();
                oi1.b.f319947b = aVar;
                application.registerActivityLifecycleCallbacks(aVar);
            }
        }
        oi1.g gVar = oi1.g.f319950a;
        CopyOnWriteArrayList copyOnWriteArrayList2 = oi1.b.f319946a;
        if (copyOnWriteArrayList2.contains(gVar)) {
            return false;
        }
        copyOnWriteArrayList2.add(gVar);
        return false;
    }
}

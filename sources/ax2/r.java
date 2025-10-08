package ax2;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import bv4.n0;
import com.tencent.mm.autogen.events.OnStartPageLifecycleMonitorEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArrayList;
import vt.i0;
import wt.e0;

/* loaded from: classes9.dex */
public final class r extends com.tencent.mm.sdk.event.n {
    public r() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnStartPageLifecycleMonitorEvent event = (OnStartPageLifecycleMonitorEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (a3.q() || a3.m()) {
            m mVar = m.f10256a;
            if (m.f10263h == null) {
                m.f10263h = Boolean.valueOf(qy1.d.g().l("clicfg_global_page_lifecycle_open_config", true, true, true));
                m2.j("MicroMsg.FinderStayTimeMonitor", "isOpenLifecycleMonitor: " + m.f10263h, null);
            }
            Boolean bool = m.f10263h;
            if (bool != null ? bool.booleanValue() : false) {
                oi1.g gVar = oi1.g.f319950a;
                CopyOnWriteArrayList copyOnWriteArrayList = oi1.g.f319956g;
                if (!copyOnWriteArrayList.contains(mVar)) {
                    copyOnWriteArrayList.add(mVar);
                }
                o oVar = m.f10257b;
                ((i0) ((e0) n0.c(e0.class))).da().s(oVar);
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Application");
                ((Application) context).registerActivityLifecycleCallbacks(new n(oVar));
                k kVar = k.f10240a;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                a3.f181960a.registerReceiver(k.f10255p, intentFilter);
            }
        }
        return false;
    }
}

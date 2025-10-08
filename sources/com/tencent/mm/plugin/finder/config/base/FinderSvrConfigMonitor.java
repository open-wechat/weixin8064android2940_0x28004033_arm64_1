package com.tencent.mm.plugin.finder.config.base;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import dl.m3;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p32.e;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/config/base/FinderSvrConfigMonitor;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/ConfigUpdatedEvent;", "<init>", "()V", "plugin-finder-config_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderSvrConfigMonitor extends IListener<ConfigUpdatedEvent> {

    /* renamed from: d, reason: collision with root package name */
    public static final FinderSvrConfigMonitor f97303d;

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f97304e;

    static {
        FinderSvrConfigMonitor finderSvrConfigMonitor = new FinderSvrConfigMonitor();
        f97303d = finderSvrConfigMonitor;
        finderSvrConfigMonitor.alive();
        f97304e = new ConcurrentHashMap(512);
    }

    private FinderSvrConfigMonitor() {
        super(b0.f50648d);
        this.__eventId = 320120113;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        WeakReference weakReference;
        e eVar;
        ConfigUpdatedEvent event = (ConfigUpdatedEvent) iEvent;
        o.g(event, "event");
        ConcurrentHashMap concurrentHashMap = f97304e;
        if (concurrentHashMap != null) {
            m3 m3Var = event.f51420g;
            String str = m3Var.f213570a;
            if (!(str == null || str.length() == 0) && (weakReference = (WeakReference) concurrentHashMap.get(m3Var.f213570a)) != null && (eVar = (e) weakReference.get()) != null) {
                m2.j("FinderSvrConfigMonitor", "config: " + m3Var.f213570a + " has update", null);
                eVar.a();
                a aVar = ((p32.a) eVar).f324078c;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        }
        return false;
    }
}

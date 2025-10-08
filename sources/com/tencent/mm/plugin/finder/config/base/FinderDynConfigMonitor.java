package com.tencent.mm.plugin.finder.config.base;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import di5.a;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p32.e;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/config/base/FinderDynConfigMonitor;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/DynamicConfigUpdatedEvent;", "<init>", "()V", "plugin-finder-config_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderDynConfigMonitor extends IListener<DynamicConfigUpdatedEvent> {

    /* renamed from: d, reason: collision with root package name */
    public static final FinderDynConfigMonitor f97301d;

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f97302e;

    static {
        FinderDynConfigMonitor finderDynConfigMonitor = new FinderDynConfigMonitor();
        f97301d = finderDynConfigMonitor;
        finderDynConfigMonitor.alive();
        f97302e = new ConcurrentHashMap();
    }

    private FinderDynConfigMonitor() {
        super(b0.f50648d);
        this.__eventId = -443124368;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        a aVar;
        DynamicConfigUpdatedEvent event = (DynamicConfigUpdatedEvent) iEvent;
        o.g(event, "event");
        for (Map.Entry entry : f97302e.entrySet()) {
            e eVar = (e) ((WeakReference) entry.getValue()).get();
            if (eVar != null) {
                eVar.a();
            }
            e eVar2 = (e) ((WeakReference) entry.getValue()).get();
            if (eVar2 != null && (aVar = ((p32.a) eVar2).f324078c) != null) {
                aVar.invoke();
            }
        }
        return false;
    }
}

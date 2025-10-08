package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/storage/FinderConfigXLabData;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/ConfigUpdatedEvent;", "<init>", "()V", "com/tencent/mm/plugin/finder/storage/t20", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderConfigXLabData extends IListener<ConfigUpdatedEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final String f118929d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f118930e;

    public FinderConfigXLabData() {
        super(com.tencent.mm.app.b0.f50648d);
        this.f118929d = "FinderConfigXLabData";
        this.f118930e = oh5.h.a(u20.f120481d);
        alive();
        this.__eventId = 320120113;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        t20 t20Var;
        ConfigUpdatedEvent event = (ConfigUpdatedEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        dl.m3 m3Var = event.f51420g;
        String str = m3Var.f213570a;
        if (!(str == null || str.length() == 0) && (t20Var = (t20) d().get(m3Var.f213570a)) != null) {
            Object obj = t20Var.f120428b;
            boolean z16 = t20Var.f120429c;
            iw1.b0 b0Var = t20Var.f120427a;
            com.tencent.mm.sdk.platformtools.m2.j(this.f118929d, Thread.currentThread().getName() + " config: " + b0Var + " has update to " + e(b0Var, obj, z16), null);
        }
        return false;
    }

    public final ConcurrentHashMap d() {
        return (ConcurrentHashMap) ((oh5.n) this.f118930e).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(iw1.b0 r17, java.lang.Object r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.storage.FinderConfigXLabData.e(iw1.b0, java.lang.Object, boolean):java.lang.Object");
    }
}

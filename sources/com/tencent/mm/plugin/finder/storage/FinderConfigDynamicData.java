package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/storage/FinderConfigDynamicData;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/DynamicConfigUpdatedEvent;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderConfigDynamicData extends IListener<DynamicConfigUpdatedEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final String f118927d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f118928e;

    public FinderConfigDynamicData() {
        super(com.tencent.mm.app.b0.f50648d);
        this.f118927d = "FinderConfigDynamicData";
        this.f118928e = oh5.h.a(c20.f119431d);
        alive();
        this.__eventId = -443124368;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        DynamicConfigUpdatedEvent event = (DynamicConfigUpdatedEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ConcurrentHashMap concurrentHashMapD = d();
        synchronized (concurrentHashMapD) {
            for (Map.Entry entry : concurrentHashMapD.entrySet()) {
                Object objE = e((String) entry.getKey(), entry.getValue());
                com.tencent.mm.sdk.platformtools.m2.j(this.f118927d, "dynamic config " + ((String) entry.getKey()) + " update to " + objE, null);
            }
        }
        return false;
    }

    public final ConcurrentHashMap d() {
        return (ConcurrentHashMap) ((oh5.n) this.f118928e).getValue();
    }

    public final Object e(String str, Object obj) {
        Object objD;
        String str2 = this.f118927d;
        try {
            if (rg0.j1.s(eo4.e.class) != null && ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b() != null) {
                if (obj instanceof Integer) {
                    ho.j jVarB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b();
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
                    objD = Integer.valueOf(jVarB.b(str, ((Integer) obj).intValue()));
                } else if (obj instanceof Long) {
                    ho.j jVarB2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b();
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
                    objD = (Long) Integer.valueOf(jVarB2.b(str, ((Integer) obj).intValue()));
                } else if (obj instanceof String) {
                    objD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d(str);
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                    String str3 = (String) obj;
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (objD == null) {
                        objD = str3;
                    }
                } else {
                    objD = obj;
                }
                Object obj2 = objD == null ? null : objD;
                if (obj2 != null) {
                    d().put(str, obj2);
                }
                com.tencent.mm.sdk.platformtools.m2.j(str2, "update finderDynamicConfValue " + str + " result=" + objD + " defaultValue=" + obj, null);
                return objD;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "update finderDynamicConfValue keyName:" + str + ", return default " + obj, null);
            return obj;
        } catch (IllegalStateException e16) {
            Object obj3 = obj == null ? null : obj;
            if (obj3 != null) {
                d().put(str, obj3);
            }
            com.tencent.mm.sdk.platformtools.m2.e(str2, "updateValue " + str + " err,defaultValue=" + obj + ", " + e16.getMessage(), null);
            return obj;
        } catch (nt0.c e17) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "updateValue " + str + " err,defaultValue=" + obj + ", " + e17.getMessage(), null);
            Object obj4 = obj != null ? obj : null;
            if (obj4 != null) {
                d().put(str, obj4);
            }
            return obj;
        }
    }
}

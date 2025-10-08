package ux;

import gf5.d6;
import gf5.e6;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b
/* loaded from: classes6.dex */
public final class d extends bv4.w implements ox.q1 {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f376530d = new ConcurrentHashMap();

    public String aa(di5.p pVar) {
        if (pVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftEventService", "eventAction is null", null);
            return "";
        }
        String str = "openecs_" + UUID.randomUUID();
        this.f376530d.put(str, pVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftEventService", "add eventId:" + str + " to map", null);
        return str;
    }

    public void da(String str, e6 eventType, d6 info) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftEventService", "triggerEcsOpenEventActionWithId, eventId:" + str, null);
        di5.p pVar = (di5.p) kotlin.jvm.internal.m0.c(this.f376530d).remove(str);
        if (pVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftEventService", "triggerEcsOpenEventActionWithId:" + str + ", event action not find.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftEventService", "triggerEcsOpenEventActionWithId:" + str + ", find event action, type:" + eventType, null);
        pVar.invoke(eventType, info);
    }
}

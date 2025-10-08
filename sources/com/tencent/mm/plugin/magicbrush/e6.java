package com.tencent.mm.plugin.magicbrush;

import java.util.HashMap;

@cv4.b
/* loaded from: classes8.dex */
public final class e6 extends bv4.w implements b4 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f139197d = ph5.c1.h(new oh5.l("MagicSclPublicService", b6.f139164d), new oh5.l("MagicEcsPublicService", c6.f139171d), new oh5.l("MagicAdPublicService", d6.f139193d));

    public j23.w aa(String serviceId) {
        kotlin.jvm.internal.o.g(serviceId, "serviceId");
        com.tencent.mm.sdk.platformtools.m2.j("MagicBrushPublicService", "providePublicServiceDelegate for ".concat(serviceId), null);
        di5.a aVar = (di5.a) this.f139197d.get(serviceId);
        j23.w wVar = aVar != null ? (j23.w) aVar.invoke() : null;
        if (wVar != null) {
            return wVar;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MagicBrushPublicService", "provide service delegate not found", null);
        return new a6();
    }
}

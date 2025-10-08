package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class v implements b41.g {

    /* renamed from: d, reason: collision with root package name */
    public final b41.d[] f72331d;

    /* renamed from: e, reason: collision with root package name */
    public final b41.d[] f72332e;

    public v(b41.d[] scenesCheckBefore, b41.d[] scenesCheckUsing) {
        kotlin.jvm.internal.o.g(scenesCheckBefore, "scenesCheckBefore");
        kotlin.jvm.internal.o.g(scenesCheckUsing, "scenesCheckUsing");
        this.f72331d = scenesCheckBefore;
        this.f72332e = scenesCheckUsing;
    }

    @Override // b41.g
    public boolean F() {
        return true;
    }

    @Override // b41.g
    public b41.c R3(b41.d scene, b41.h hVar) {
        kotlin.jvm.internal.o.g(scene, "scene");
        for (b41.d dVar : this.f72331d) {
            if (o.f72305a.a(dVar).a()) {
                b41.a aVar = new b41.a(s.a(dVar));
                m2.j("MicroMsg.AVDeviceUsageMainService", "canIUse, scene: " + scene + ", status: " + aVar, null);
                return aVar;
            }
        }
        b41.b bVar = b41.b.f11846a;
        m2.j("MicroMsg.AVDeviceUsageMainService", "canIUse, scene: " + scene + ", status: " + bVar, null);
        if (hVar != null) {
            u uVar = new u(new r(hVar));
            for (b41.d dVar2 : this.f72332e) {
                j jVarA = o.f72305a.a(dVar2);
                if (jVarA instanceof i) {
                    m2.j("MicroMsg.AVDeviceUsageMainService", "canIUse, observe " + dVar2, null);
                    i observable = (i) jVarA;
                    kotlin.jvm.internal.o.g(observable, "observable");
                    uVar.f72329e.add(observable);
                    ue.e.e(new t(observable, uVar));
                }
            }
        }
        return bVar;
    }

    @Override // b41.g
    public void T(b41.d scene, boolean z16, String token) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(token, "token");
    }
}

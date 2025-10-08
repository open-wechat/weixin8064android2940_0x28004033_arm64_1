package com.tencent.mm.feature.appbrand.support;

import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.magicbrush.p4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes8.dex */
public final class l implements yr.b {

    /* renamed from: d */
    public final List f61981d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.task.j f61982e;

    public l(com.tencent.mm.plugin.appbrand.task.j jVar, t tVar) {
        this.f61982e = jVar;
        Collection<com.tencent.luggage.sdk.processes.s> collectionH = jVar.h();
        ArrayList arrayList = new ArrayList(ph5.d0.q(collectionH, 10));
        for (com.tencent.luggage.sdk.processes.s sVar : collectionH) {
            kotlin.jvm.internal.o.e(sVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.task.AppBrandMiniProgramRecord");
            tVar.getClass();
            arrayList.add(new s((com.tencent.mm.plugin.appbrand.task.n) sVar));
        }
        this.f61981d = arrayList;
    }

    @Override // yr.b
    public boolean a() {
        com.tencent.mm.plugin.appbrand.task.j jVar = this.f61982e;
        jVar.j();
        return jVar.l();
    }

    @Override // yr.b
    public void b() {
        this.f61982e.m();
    }

    @Override // yr.b
    /* renamed from: d */
    public yr.d getF61936f() {
        return this.f61982e.f29158c == LuggageServiceType.f29143f ? yr.d.WAGAME : yr.d.WASERVICE;
    }

    @Override // yr.b
    public void e() {
        if (!((ArrayList) this.f61981d).isEmpty()) {
            String strI = this.f61982e.i();
            if (strI == null) {
                return;
            }
            com.tencent.mm.ipcinvoker.extension.l.a(strI, IPCVoid.f64407d, com.tencent.mm.plugin.appbrand.task.s1.class, null);
            return;
        }
        String f61934d = getF61934d();
        if (f61934d == null) {
            f61934d = "";
        }
        if (wk5.i0.l(f61934d, "appbrand1", false) && p4.f139359c) {
            m2.j("MicroMsg.AppBrandProcessManagerServiceImpl", "releasePreloadedAndSparedEnvironment skip appbrand1 for mb2.0", null);
        } else {
            b();
        }
    }

    @Override // yr.b
    /* renamed from: f */
    public String getF61934d() {
        return this.f61982e.i();
    }

    @Override // yr.b
    /* renamed from: g */
    public List getF61935e() {
        return this.f61981d;
    }

    @Override // yr.b
    public boolean h() {
        return this.f61982e.f83868m;
    }
}

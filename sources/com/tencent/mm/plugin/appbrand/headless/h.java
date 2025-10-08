package com.tencent.mm.plugin.appbrand.headless;

import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.concurrent.atomic.AtomicBoolean;
import oh5.f0;

/* loaded from: classes8.dex */
public final class h extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ int f73871d;

    /* renamed from: e */
    public final /* synthetic */ p f73872e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i16, p pVar) {
        super(3);
        this.f73871d = i16;
        this.f73872e = pVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String strI;
        AppBrandInitConfigWC config = (AppBrandInitConfigWC) obj;
        AppBrandStatObject stat = (AppBrandStatObject) obj2;
        com.tencent.mm.plugin.appbrand.task.j jVar = (com.tencent.mm.plugin.appbrand.task.j) obj3;
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(stat, "stat");
        config.M1 = com.tencent.luggage.sdk.launching.p.HEADLESS;
        if (jVar != null) {
            jVar.f83868m = true;
        }
        g gVar = new g(this.f73872e, jVar);
        int i16 = this.f73871d;
        if (jVar == null || (strI = jVar.i()) == null) {
            strI = z9.f182654f;
        }
        kotlin.jvm.internal.o.d(strI);
        m2.j("MicroMsg.AppBrandHeadlessStartService", "bindRemoteService requestId:" + i16 + ", appId:" + config.f72848d + ", remoteProcessName:" + strI, null);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        d dVar = new d(strI, i16, atomicBoolean, gVar);
        d0.a(strI, dVar);
        d0.d(strI, new BindRemoteServiceData(config, stat, i16), b.f73853d.getClass(), new c(atomicBoolean, gVar, strI, dVar, i16));
        return f0.f319900a;
    }
}

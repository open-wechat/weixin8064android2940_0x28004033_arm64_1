package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.sdk.platformtools.i7;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes8.dex */
public class q0 implements i7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f85277d;

    public q0(r0 r0Var) {
        this.f85277d = r0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUserCaptureScreenMonitor", "onScreenShot callback", null);
        r0 r0Var = this.f85277d;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = r0Var.f85286c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOnUserCaptureScreenEvent", "user capture screen event dispatch, appId:%s", lVar.getAppId());
        com.tencent.mm.plugin.appbrand.jsapi.u0 u0Var = new com.tencent.mm.plugin.appbrand.jsapi.u0();
        u0Var.u(lVar);
        u0Var.m();
        Iterator it = ((CopyOnWriteArraySet) r0Var.f85284a).iterator();
        while (it.hasNext()) {
            ((i7) it.next()).t0(str, j16, false);
        }
    }
}

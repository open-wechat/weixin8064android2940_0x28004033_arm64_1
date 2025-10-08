package com.tencent.mm.plugin.appbrand;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class t7 extends wg.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k6 f83771b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(k6 k6Var, boolean z16) {
        super(z16);
        this.f83771b = k6Var;
    }

    @Override // wg.f, wg.g
    public boolean c(wg.c cVar, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "onStateChanged receive event\uff1a%s", str);
        if (!str.equals(dh.e1.a(com.tencent.mm.sdk.platformtools.a3.f181960a))) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "receive ACTION_POWER_SAVE_MODE_CHANGED", null);
        d41.a aVar = new d41.a();
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f83771b.f70473p;
        boolean zIsOnPowerSavedMode = ((vb) bv4.n0.c(vb.class)).isOnPowerSavedMode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnBatteryInfoChangeJsApiEvent", "dispatch save battery change to web \uff0c isLowPowerModeEnabled:%b", Boolean.valueOf(zIsOnPowerSavedMode));
        HashMap map = new HashMap();
        map.put("isLowPowerModeEnabled", Boolean.valueOf(zIsOnPowerSavedMode));
        aVar.u(c0Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnBatteryInfoChangeJsApiEvent", "dispatch battery event", null);
        aVar.t(map);
        aVar.m();
        return false;
    }
}

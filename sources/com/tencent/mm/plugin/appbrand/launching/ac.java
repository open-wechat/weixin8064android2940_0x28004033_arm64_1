package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import wq4.ox;
import wq4.px;

/* loaded from: classes8.dex */
public final class ac {

    /* renamed from: a, reason: collision with root package name */
    public final String f79625a;

    /* renamed from: b, reason: collision with root package name */
    public final zb f79626b;

    public ac(String str, String str2, String str3, zb zbVar) {
        this.f79625a = str;
        this.f79626b = zbVar;
    }

    public static com.tencent.mm.modelbase.o a(String str, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ox oxVar = new ox();
        oxVar.f406864d = str;
        oxVar.f406865e = str2;
        oxVar.f406866f = str3;
        lVar.f66574a = oxVar;
        lVar.f66575b = new px();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/checkdemoinfo";
        lVar.f66577d = 1124;
        return lVar.a();
    }

    public final void b(int i16, String str, String str2) {
        zb zbVar;
        x0$$a x0__a;
        x0 x0Var;
        p0 p0Var;
        boolean zK = com.tencent.mm.plugin.appbrand.app.h9.ga().k(this.f79625a, i16, str, str2, 0L, 0L);
        if (zK) {
            String str3 = this.f79625a;
            hb1.g.a(str3, i16);
            ((xc1.g) com.tencent.mm.plugin.appbrand.app.h9.Ma(xc1.g.class)).x0(str3, i16, xc1.d.f422324a);
        }
        if (!zK || (zbVar = this.f79626b) == null || (p0Var = (x0Var = (x0__a = (x0$$a) zbVar).f80440a).f80166e) == null) {
            return;
        }
        String[] strArr = {null};
        boolean zA = ((a1) p0Var).a(strArr);
        boolean[] zArr = x0__a.f80441b;
        if (!zA) {
            zArr[0] = true;
            return;
        }
        zArr[0] = false;
        String str4 = strArr[0];
        nh5.a.d(null, str4);
        if (ym5.l.c(x0Var.f80433t, str4)) {
            return;
        }
        LaunchParcel launchParcel = x0Var.f80431r;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreLaunchProcessWC", "resetInstanceId for username[%s] appId[%s] %s -> %s", launchParcel.f80015d, launchParcel.f80016e, x0Var.f80433t, str4);
        x0Var.f80433t = str4;
    }
}

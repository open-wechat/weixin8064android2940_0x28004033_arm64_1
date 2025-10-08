package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WeAppOpenForceSyncOrAsyncGetResourceStruct;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import java.util.concurrent.Callable;
import wq4.fv3;

/* loaded from: classes8.dex */
public class nb implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e9 f79950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g9 f79951e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f79952f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pb f79953g;

    public nb(pb pbVar, e9 e9Var, g9 g9Var, boolean z16) {
        this.f79953g = pbVar;
        this.f79950d = e9Var;
        this.f79951e = g9Var;
        this.f79952f = z16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        pb pbVar = this.f79953g;
        int i16 = pbVar.f80058z;
        int i17 = pbVar.f80045m;
        int i18 = pbVar.f80044i;
        String str = pbVar.f80043h;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "checkIfNeedSyncLaunch secFlagForSinglePageMode:%d", Integer.valueOf(i16));
            k91.d.a(25, str, i18, i17);
            return Boolean.TRUE;
        }
        int[] iArr = AppBrandGlobalSystemConfig.b().f72797t;
        boolean z16 = false;
        int i19 = pbVar.f80048p;
        if (iArr != null && xn.a.a(iArr, i19)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "checkIfNeedSyncLaunch, hit scene[%d] return true, appId[%s]", Integer.valueOf(i19), str);
            k91.d.a(21, str, i18, i17);
            return Boolean.TRUE;
        }
        e9 e9Var = this.f79950d;
        g9 g9Var = this.f79951e;
        if (!e9Var.get(g9Var, "appId")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "checkIfNeedSyncLaunch, get NULL record, return true, appId[%s]", str);
            k91.d.a(22, str, i18, i17);
            return Boolean.TRUE;
        }
        if (g9Var != null && g9Var.field_jsapiInfo != null) {
            z16 = true;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "checkIfNeedSyncLaunch, get INVALID record, return true, appId[%s]", str);
            k91.d.a(23, str, i18, i17);
            return Boolean.TRUE;
        }
        if (com.tencent.mm.plugin.appbrand.appcache.h7.f71176d && this.f79952f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "checkIfNeedSyncLaunch, isLocalAssert, return true, appId[%s]", str);
            return Boolean.TRUE;
        }
        fv3 fv3Var = g9Var.field_launchAction;
        int i26 = fv3Var == null ? -1 : fv3Var.f399419d;
        if (1 != i26) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "checkIfNeedSyncLaunch, cached infoLaunchAction[%d], return true, appId[%s]", Integer.valueOf(i26), str);
            if (i26 == 2) {
                k91.d.a(32, str, i18, i17);
            } else if (i26 == 3) {
                k91.d.a(33, str, i18, i17);
            } else if (i26 == 4) {
                k91.d.a(34, str, i18, i17);
            } else if (i26 == 5) {
                k91.d.a(35, str, i18, i17);
            } else if (i26 != 6) {
                k91.d.a(31, str, i18, i17);
            } else {
                k91.d.a(36, str, i18, i17);
            }
            return Boolean.TRUE;
        }
        if (g9Var.field_expiredAtTimestampSeconds > 0) {
            long jE = nt0.kc.e();
            if (g9Var.field_expiredAtTimestampSeconds <= jE) {
                boolean zE = d9.e();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckLaunchInfo", "checkIfNeedSyncLaunch, force update by expiredAtTimestampSeconds[%d], now[%d], appId[%s], isUnderWeakNet[%b]", Long.valueOf(g9Var.field_expiredAtTimestampSeconds), Long.valueOf(jE), str, Boolean.valueOf(zE));
                if (!zE) {
                    k91.d.a(24, str, i18, i17);
                    return Boolean.TRUE;
                }
                try {
                    WeAppOpenForceSyncOrAsyncGetResourceStruct weAppOpenForceSyncOrAsyncGetResourceStruct = new WeAppOpenForceSyncOrAsyncGetResourceStruct();
                    weAppOpenForceSyncOrAsyncGetResourceStruct.f59407e = weAppOpenForceSyncOrAsyncGetResourceStruct.b("Appid", str, true);
                    weAppOpenForceSyncOrAsyncGetResourceStruct.f59408f = weAppOpenForceSyncOrAsyncGetResourceStruct.b("Username", pbVar.f80053u, true);
                    weAppOpenForceSyncOrAsyncGetResourceStruct.f59409g = i18;
                    weAppOpenForceSyncOrAsyncGetResourceStruct.f59410h = i17;
                    weAppOpenForceSyncOrAsyncGetResourceStruct.f59411i = 2L;
                    weAppOpenForceSyncOrAsyncGetResourceStruct.f59412j = 1L;
                    weAppOpenForceSyncOrAsyncGetResourceStruct.k();
                } catch (Exception unused) {
                }
                return Boolean.FALSE;
            }
        }
        return Boolean.FALSE;
    }
}

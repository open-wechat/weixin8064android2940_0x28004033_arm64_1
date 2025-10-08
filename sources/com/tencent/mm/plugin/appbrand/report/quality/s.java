package com.tencent.mm.plugin.appbrand.report.quality;

import android.os.SystemClock;
import com.eclipsesource.mmv8.Platform;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.app.f6;
import com.tencent.mm.app.g6;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityCGISpeedStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityOpenStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemContactCGIStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemLaunchCGIStruct;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;

/* loaded from: classes8.dex */
public abstract class s {
    public static final WeAppQualitySystemContactCGIStruct a(QualitySession session) {
        kotlin.jvm.internal.o.g(session, "session");
        WeAppQualitySystemContactCGIStruct weAppQualitySystemContactCGIStruct = new WeAppQualitySystemContactCGIStruct();
        weAppQualitySystemContactCGIStruct.f59817e = weAppQualitySystemContactCGIStruct.b("AppId", session.f83043e, true);
        weAppQualitySystemContactCGIStruct.f59816d = weAppQualitySystemContactCGIStruct.b("InstanceId", session.f83042d, true);
        int i16 = session.f83044f;
        weAppQualitySystemContactCGIStruct.f59819g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.g0.demo : fl.g0.debug : fl.g0.release;
        weAppQualitySystemContactCGIStruct.f59820h = session.f83045g;
        weAppQualitySystemContactCGIStruct.f59822j = session.f83046h;
        weAppQualitySystemContactCGIStruct.f59818f = session.f83047i;
        return weAppQualitySystemContactCGIStruct;
    }

    public static final WeAppQualitySystemLaunchCGIStruct b(QualitySession session) {
        kotlin.jvm.internal.o.g(session, "session");
        WeAppQualitySystemLaunchCGIStruct weAppQualitySystemLaunchCGIStruct = new WeAppQualitySystemLaunchCGIStruct();
        weAppQualitySystemLaunchCGIStruct.f59858e = weAppQualitySystemLaunchCGIStruct.b("AppId", session.f83043e, true);
        weAppQualitySystemLaunchCGIStruct.f59857d = weAppQualitySystemLaunchCGIStruct.b("InstanceId", session.f83042d, true);
        int i16 = session.f83044f;
        weAppQualitySystemLaunchCGIStruct.f59860g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.n0.demo : fl.n0.debug : fl.n0.release;
        weAppQualitySystemLaunchCGIStruct.f59861h = session.f83045g;
        weAppQualitySystemLaunchCGIStruct.f59863j = session.f83046h;
        weAppQualitySystemLaunchCGIStruct.f59859f = session.f83047i;
        return weAppQualitySystemLaunchCGIStruct;
    }

    public static final int c() {
        String strB = n2.b(a3.f181960a);
        if (kotlin.jvm.internal.o.b(strB, Platform.UNKNOWN)) {
            return 0;
        }
        if (kotlin.jvm.internal.o.b(strB, "wifi")) {
            return 1;
        }
        if (kotlin.jvm.internal.o.b(strB, "2g")) {
            return 2;
        }
        if (kotlin.jvm.internal.o.b(strB, "3g")) {
            return 3;
        }
        if (kotlin.jvm.internal.o.b(strB, "4g")) {
            return 4;
        }
        return kotlin.jvm.internal.o.b(strB, "offline") ? 5 : 10000;
    }

    public static final long d() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        g6 g6Var = g6.INSTANCE;
        long jD = g6Var.d(f6.UNTIL_KERNEL_STARTUP_END);
        if (jD <= -1) {
            return 0L;
        }
        long j16 = g6Var.f50805g;
        boolean z16 = x8.f182599a;
        return (System.currentTimeMillis() - (SystemClock.elapsedRealtime() - j16)) + jD;
    }

    public static final void e(k6 runtime, boolean z16, boolean z17) {
        String strA;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        QualitySessionRuntime qualitySessionRuntimeA = c.a(runtime);
        kotlin.jvm.internal.o.d(qualitySessionRuntimeA);
        WeAppQualityOpenStruct weAppQualityOpenStruct = new WeAppQualityOpenStruct();
        weAppQualityOpenStruct.f59670e = weAppQualityOpenStruct.b("AppId", qualitySessionRuntimeA.f83043e, true);
        weAppQualityOpenStruct.f59671f = qualitySessionRuntimeA.f83047i;
        int i16 = qualitySessionRuntimeA.f83044f;
        weAppQualityOpenStruct.f59672g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.z.demo : fl.z.debug : fl.z.release;
        weAppQualityOpenStruct.f59673h = qualitySessionRuntimeA.f83045g;
        weAppQualityOpenStruct.f59674i = runtime.H1().f82713f;
        String str = runtime.H1().f82714g;
        weAppQualityOpenStruct.f59690y = weAppQualityOpenStruct.b("SceneNote", (str == null || (strA = eo.r0.a(str)) == null) ? null : ym5.l.t(strA, 0, 1024), true);
        if (1036 == runtime.H1().f82713f || 1346 == runtime.H1().f82713f) {
            AppBrandLaunchReferrer appBrandLaunchReferrer = runtime.a0().D;
            weAppQualityOpenStruct.f59680o = weAppQualityOpenStruct.b("scene_data", appBrandLaunchReferrer != null ? appBrandLaunchReferrer.f72895e : null, true);
        }
        weAppQualityOpenStruct.f59676k = weAppQualityOpenStruct.b("networkType", n2.b(a3.f181960a), true);
        weAppQualityOpenStruct.f59678m = weAppQualityOpenStruct.b("UserName", runtime.a0().f28810x, true);
        weAppQualityOpenStruct.f59669d = weAppQualityOpenStruct.b("InstanceId", qualitySessionRuntimeA.f83042d, true);
        weAppQualityOpenStruct.f59689x = weAppQualityOpenStruct.b("sessionId", runtime.a0().f28806v, true);
        weAppQualityOpenStruct.f59677l = z16 ? 0L : 1L;
        weAppQualityOpenStruct.f59675j = qualitySessionRuntimeA.f83053q;
        weAppQualityOpenStruct.f59679n = Long.valueOf(z17 ? 1L : 0L).longValue();
        weAppQualityOpenStruct.f59681p = qualitySessionRuntimeA.b();
        String strX = runtime.X();
        if (strX == null) {
            strX = "";
        }
        String strB = o21.a.b(strX);
        weAppQualityOpenStruct.f59682q = weAppQualityOpenStruct.b(ConstantsKinda.INTENT_LITEAPP_PATH, strB != null ? ym5.l.t(strB, 0, 1024) : null, true);
        AppBrandRuntimeReloadReportBundle appBrandRuntimeReloadReportBundle = runtime.a0().Q1;
        if (appBrandRuntimeReloadReportBundle != null) {
            weAppQualityOpenStruct.f59683r = weAppQualityOpenStruct.b("reload_referrer", appBrandRuntimeReloadReportBundle.f80272d, true);
            weAppQualityOpenStruct.f59684s = weAppQualityOpenStruct.b("reload_reason", appBrandRuntimeReloadReportBundle.f80273e, true);
        }
        weAppQualityOpenStruct.f59685t = qualitySessionRuntimeA.f83049n ? 1 : 0;
        weAppQualityOpenStruct.f59686u = runtime.a0().C1;
        weAppQualityOpenStruct.f59687v = runtime.a0().M1.f29140d;
        weAppQualityOpenStruct.f59688w = weAppQualityOpenStruct.b("shortLink", runtime.a0().f28809w1, true);
        weAppQualityOpenStruct.f59691z = n2.a(qualitySessionRuntimeA.F);
        ICommLibReader iCommLibReaderL2 = runtime.l2(false);
        weAppQualityOpenStruct.A = weAppQualityOpenStruct.b("PubLibVersion", iCommLibReaderL2 != null ? iCommLibReaderL2.Z0() : null, true);
        weAppQualityOpenStruct.B = qualitySessionRuntimeA.f83050o;
        m2.j("MicroMsg.AppStartupPerformanceReportUtil", "qualityOpen report username[" + runtime.a0().f28810x + "] appId[" + runtime.f70470m + "], instanceId[" + weAppQualityOpenStruct.f59669d + "], sessionId[" + weAppQualityOpenStruct.f59689x + ']', null);
        weAppQualityOpenStruct.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x019a  */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String f(com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.quality.s.f(com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel, java.lang.String, boolean):java.lang.String");
    }

    public static final void g(LaunchParcel parcel, String instanceId, String str) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        if (parcel.f80024o.f82720p != null) {
            WeAppQualityCGISpeedStruct weAppQualityCGISpeedStruct = new WeAppQualityCGISpeedStruct();
            weAppQualityCGISpeedStruct.f59520d = weAppQualityCGISpeedStruct.b("instanceId", instanceId, true);
            weAppQualityCGISpeedStruct.f59530n = parcel.f80024o.f82720p.getInt("CgiSpeedOutSideStructCgiNo");
            weAppQualityCGISpeedStruct.f59526j = weAppQualityCGISpeedStruct.b("networkType", parcel.f80024o.f82720p.getString("CgiSpeedOutSideStructNetworkType"), true);
            weAppQualityCGISpeedStruct.f59522f = weAppQualityCGISpeedStruct.b(d4.COL_USERNAME, parcel.f80015d, true);
            weAppQualityCGISpeedStruct.f59521e = weAppQualityCGISpeedStruct.b("appid", str, true);
            weAppQualityCGISpeedStruct.f59529m = parcel.f80024o.f82720p.getInt("CgiSpeedOutSideStructBizRet");
            weAppQualityCGISpeedStruct.f59525i = parcel.f80024o.f82720p.getLong("CgiSpeedOutSideStructCostTime");
            weAppQualityCGISpeedStruct.f59524h = parcel.f80024o.f82720p.getLong("CgiSpeedOutSideStructEndTimeStamp");
            weAppQualityCGISpeedStruct.f59527k = parcel.f80024o.f82720p.getLong("CgiSpeedOutSideStructResponseSize");
            weAppQualityCGISpeedStruct.f59528l = parcel.f80024o.f82720p.getInt("CgiSpeedOutSideStructRet");
            weAppQualityCGISpeedStruct.f59523g = parcel.f80024o.f82720p.getLong("CgiSpeedOutSideStructStartTimeStamp");
            weAppQualityCGISpeedStruct.k();
        }
    }
}

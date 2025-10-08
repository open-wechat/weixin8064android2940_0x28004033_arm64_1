package dz0;

import com.tencent.mm.autogen.mmdata.rpt.FlutterCrashReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FlutterExceptionReportStruct;

/* loaded from: classes11.dex */
public final class fa {
    public fa(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String str) {
        String strR = wk5.i0.r(str, ",", "#", false);
        if (strR.length() <= 3000) {
            return strR;
        }
        String strSubstring = strR.substring(0, 3000);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void b(boolean z16, String str, String str2, String str3, long j16, String str4, String str5, String str6) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterFoundationCrashPlugin", "reportKv: ", null);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FlutterCrashReportStruct flutterCrashReportStruct = new FlutterCrashReportStruct();
        flutterCrashReportStruct.f55299d = z16 ? 1L : 0L;
        flutterCrashReportStruct.f55300e = flutterCrashReportStruct.b("error", str != null ? wk5.i0.r(str, ",", "#", false) : null, true);
        flutterCrashReportStruct.f55301f = flutterCrashReportStruct.b("stackTrace", str2 != null ? a(str2) : "", true);
        flutterCrashReportStruct.f55302g = jCurrentTimeMillis / 1000;
        flutterCrashReportStruct.f55303h = flutterCrashReportStruct.b("pluginName", str3, true);
        flutterCrashReportStruct.f55304i = System.currentTimeMillis() - j16;
        flutterCrashReportStruct.f55305j = System.currentTimeMillis() - com.tencent.mm.app.z.f51270a.getApplicationStartMillisTime();
        flutterCrashReportStruct.f55306k = flutterCrashReportStruct.b("flutter_revision", qq2.h.a(), true);
        flutterCrashReportStruct.f55307l = flutterCrashReportStruct.b("widgetInformation", str4 != null ? wk5.i0.r(str4, ",", "#", false) : null, true);
        flutterCrashReportStruct.f55308m = flutterCrashReportStruct.b("lastBuildWidget", str5 != null ? wk5.i0.r(str5, ",", "#", false) : null, true);
        flutterCrashReportStruct.f55309n = flutterCrashReportStruct.b("lastSetStateStack", str6 != null ? a(str6) : "", true);
        flutterCrashReportStruct.f55310o = flutterCrashReportStruct.b("rev", com.tencent.mm.sdk.platformtools.z.f182620e, true);
        flutterCrashReportStruct.k();
    }

    public final void c(boolean z16, String str, String str2, String str3, long j16, String str4, String str5, String str6) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterFoundationCrashPlugin", "reportKv: ", null);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FlutterExceptionReportStruct flutterExceptionReportStruct = new FlutterExceptionReportStruct();
        flutterExceptionReportStruct.f55340d = z16 ? 1L : 0L;
        flutterExceptionReportStruct.f55341e = flutterExceptionReportStruct.b("error", str != null ? wk5.i0.r(str, ",", "#", false) : null, true);
        flutterExceptionReportStruct.f55342f = flutterExceptionReportStruct.b("stackTrace", str2 != null ? a(str2) : "", true);
        flutterExceptionReportStruct.f55343g = jCurrentTimeMillis / 1000;
        flutterExceptionReportStruct.f55344h = flutterExceptionReportStruct.b("pluginName", str3, true);
        flutterExceptionReportStruct.f55345i = System.currentTimeMillis() - j16;
        flutterExceptionReportStruct.f55346j = System.currentTimeMillis() - com.tencent.mm.app.z.f51270a.getApplicationStartMillisTime();
        flutterExceptionReportStruct.f55347k = flutterExceptionReportStruct.b("flutter_revision", qq2.h.a(), true);
        flutterExceptionReportStruct.f55348l = flutterExceptionReportStruct.b("widgetInformation", str4 != null ? wk5.i0.r(str4, ",", "#", false) : null, true);
        flutterExceptionReportStruct.f55349m = flutterExceptionReportStruct.b("lastBuildWidget", str5 != null ? wk5.i0.r(str5, ",", "#", false) : null, true);
        flutterExceptionReportStruct.f55350n = flutterExceptionReportStruct.b("lastSetStateStack", str6 != null ? a(str6) : "", true);
        flutterExceptionReportStruct.f55351o = flutterExceptionReportStruct.b("rev", com.tencent.mm.sdk.platformtools.z.f182620e, true);
        flutterExceptionReportStruct.k();
    }
}

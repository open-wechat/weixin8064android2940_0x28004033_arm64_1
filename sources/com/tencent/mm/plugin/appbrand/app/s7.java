package com.tencent.mm.plugin.appbrand.app;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.autogen.mmdata.rpt.Skyline_Dart_Crash_ReporterStruct;

/* loaded from: classes11.dex */
public class s7 extends oe.a {
    @Override // oe.a
    public void a(oe.b bVar) {
        super.a(bVar);
        try {
            Skyline_Dart_Crash_ReporterStruct skyline_Dart_Crash_ReporterStruct = new Skyline_Dart_Crash_ReporterStruct();
            skyline_Dart_Crash_ReporterStruct.f57503d = skyline_Dart_Crash_ReporterStruct.b("Runtime", com.tencent.mm.app.z.f51272c, true);
            skyline_Dart_Crash_ReporterStruct.f57504e = skyline_Dart_Crash_ReporterStruct.b("CurrentActivity", com.tencent.mm.app.x.INSTANCE.h(), true);
            skyline_Dart_Crash_ReporterStruct.f57505f = skyline_Dart_Crash_ReporterStruct.b("CurrentThread", Thread.currentThread().getName(), true);
            skyline_Dart_Crash_ReporterStruct.f57506g = skyline_Dart_Crash_ReporterStruct.b("ExtraCrashMsg", j21.f.f276188a.a().replaceAll(",", "_"), true);
            skyline_Dart_Crash_ReporterStruct.f57507h = skyline_Dart_Crash_ReporterStruct.b("DeviceParameters", bVar.f318863a.replaceAll(",", "_"), true);
            skyline_Dart_Crash_ReporterStruct.f57508i = skyline_Dart_Crash_ReporterStruct.b("CustomParameters", bVar.f318864b.replaceAll(",", "_"), true);
            skyline_Dart_Crash_ReporterStruct.f57509j = skyline_Dart_Crash_ReporterStruct.b("ApplicationParameters", bVar.f318865c.replaceAll(",", "_"), true);
            skyline_Dart_Crash_ReporterStruct.f57510k = skyline_Dart_Crash_ReporterStruct.b(ExifInterface.TAG_DATETIME, bVar.f318866d, true);
            skyline_Dart_Crash_ReporterStruct.f57511l = skyline_Dart_Crash_ReporterStruct.b("Context", bVar.f318867e, true);
            skyline_Dart_Crash_ReporterStruct.f57512m = skyline_Dart_Crash_ReporterStruct.b("CrashContent", ym5.l.t(bVar.f318868f.replaceAll(",", "_"), 0, 1024), true);
            skyline_Dart_Crash_ReporterStruct.f57513n = bVar.f318869g;
            skyline_Dart_Crash_ReporterStruct.f57514o = skyline_Dart_Crash_ReporterStruct.b("Revision", qq2.h.a(), true);
            skyline_Dart_Crash_ReporterStruct.k();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSkylineBootGuard", "report fail: %s", e16);
        }
    }
}

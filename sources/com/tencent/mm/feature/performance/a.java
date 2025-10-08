package com.tencent.mm.feature.performance;

import android.util.Log;
import com.tencent.mm.autogen.mmdata.rpt.AlarmCrashStatisticsStruct;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class a implements qj.a {
    public String a() {
        try {
            return Log.getStackTraceString(new Throwable());
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AlarmHelperReportCrashImpl", "getStack() %s", e16.getMessage());
            boolean z16 = x8.f182599a;
            return com.tencent.mm.sdk.platformtools.c4.b(true);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AlarmHelperReportCrashImpl", "getStack() %s", e17.getMessage());
            boolean z17 = x8.f182599a;
            return com.tencent.mm.sdk.platformtools.c4.b(true);
        }
    }

    public void b(int i16, int i17, String str) {
        try {
            AlarmCrashStatisticsStruct alarmCrashStatisticsStruct = new AlarmCrashStatisticsStruct();
            alarmCrashStatisticsStruct.f52378e = alarmCrashStatisticsStruct.b("ProcessName", com.tencent.mm.app.z.f51272c, true);
            alarmCrashStatisticsStruct.f52377d = i16;
            alarmCrashStatisticsStruct.f52379f = i17;
            alarmCrashStatisticsStruct.f52380g = alarmCrashStatisticsStruct.b("Stack", a(), true);
            alarmCrashStatisticsStruct.k();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AlarmHelperReportCrashImpl", "AlarmHelper.IReportCrash Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }
}

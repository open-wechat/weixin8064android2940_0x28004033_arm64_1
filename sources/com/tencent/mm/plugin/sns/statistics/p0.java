package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.autogen.mmdata.rpt.SnsVideoPublishLogStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class p0 {

    /* renamed from: b */
    public static String f155224b = "";

    /* renamed from: d */
    public static boolean f155226d;

    /* renamed from: e */
    public static boolean f155227e;

    /* renamed from: g */
    public static long f155229g;

    /* renamed from: a */
    public static final p0 f155223a = new p0();

    /* renamed from: c */
    public static SnsVideoPublishLogStruct f155225c = new SnsVideoPublishLogStruct();

    /* renamed from: f */
    public static final HashMap f155228f = new HashMap();

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getIsBackgroundUserType", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
        d dVar = d.f155086a;
        int i16 = (dVar.g() || dVar.h()) ? 1 : 0;
        SnsMethodCalculate.markEndTimeMs("getIsBackgroundUserType", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
        return i16;
    }

    public final void b(int i16) {
        SnsMethodCalculate.markStartTimeMs("reportUserAction", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
        m2.j("MicroMsg.SnsVideoPublishReporter", "reportUserAction: " + i16 + ", " + f155224b + ", " + f155226d + ", " + f155227e, null);
        if (!f155226d) {
            c();
            SnsMethodCalculate.markEndTimeMs("reportUserAction", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
            return;
        }
        if (i16 == 3 && f155227e) {
            m2.j("MicroMsg.SnsVideoPublishReporter", "reportUserAction >> report is fake video publish", null);
            HashMap map = f155228f;
            String str = f155225c.f57873d;
            kotlin.jvm.internal.o.f(str, "getSessionid(...)");
            map.put(str, f155225c);
        } else {
            SnsVideoPublishLogStruct snsVideoPublishLogStruct = f155225c;
            snsVideoPublishLogStruct.f57874e = i16;
            snsVideoPublishLogStruct.f57875f = a();
            f155225c.k();
        }
        c();
        SnsMethodCalculate.markEndTimeMs("reportUserAction", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
        m2.j("MicroMsg.SnsVideoPublishReporter", "reset >> " + f155224b, null);
        f155225c = new SnsVideoPublishLogStruct();
        f155226d = false;
        f155227e = false;
        f155229g = 0L;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
    }

    public final void d(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsCurrentFakeVideo", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
        m2.j("MicroMsg.SnsVideoPublishReporter", "setIsCurrentFakeVideo >> " + z16, null);
        f155227e = z16;
        SnsMethodCalculate.markEndTimeMs("setIsCurrentFakeVideo", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
    }

    public final void e(long j16) {
        SnsMethodCalculate.markStartTimeMs("updateVideoMuxTime", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
        SnsVideoPublishLogStruct snsVideoPublishLogStruct = f155225c;
        long j17 = snsVideoPublishLogStruct.f57880k;
        snsVideoPublishLogStruct.f57880k = j16;
        m2.j("MicroMsg.SnsVideoPublishReporter", "updateVideoMuxTime >> sessionId: " + f155225c.f57873d + ", time: " + j16 + ", lastMuxTime: " + j17 + ", currentMuxTime: " + f155225c.f57880k, null);
        SnsMethodCalculate.markEndTimeMs("updateVideoMuxTime", "com.tencent.mm.plugin.sns.statistics.SnsVideoPublishReporter");
    }
}

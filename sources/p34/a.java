package p34;

import com.tencent.mm.autogen.mmdata.rpt.WACanvasPerformanceReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f324097a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f324098b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f324099c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final int f324100d = 16;

    /* renamed from: e, reason: collision with root package name */
    public static final int f324101e = 17;

    public final void a(String str, long j16, long j17, long j18) {
        WACanvasPerformanceReportStruct wACanvasPerformanceReportStruct = new WACanvasPerformanceReportStruct();
        wACanvasPerformanceReportStruct.f58987d = wACanvasPerformanceReportStruct.b("AppId", "wx2f3fb5db9f226462", true);
        wACanvasPerformanceReportStruct.f58990g = j17;
        wACanvasPerformanceReportStruct.f58991h = wACanvasPerformanceReportStruct.b("Scene", str, true);
        wACanvasPerformanceReportStruct.f58988e = j16;
        wACanvasPerformanceReportStruct.f58989f = j18;
        m2.j("MagicLiveCardReporter", "eventType:" + j16 + " report appId:" + wACanvasPerformanceReportStruct.f58987d + " sessionId:" + wACanvasPerformanceReportStruct.f58990g + " scene:" + wACanvasPerformanceReportStruct.f58991h + " eventTimestamp:" + wACanvasPerformanceReportStruct.f58989f, null);
        wACanvasPerformanceReportStruct.k();
    }

    public final void b(String frameSetName) {
        o.g(frameSetName, "frameSetName");
        m2.j("MagicLiveCardReporter", "markStartTimeForScene frameSetName:".concat(frameSetName), null);
        HashMap map = f324098b;
        if (map.containsKey(frameSetName)) {
            m2.e("MagicLiveCardReporter", "markStartTimeForScene sessionIdMap already has frameSetName:".concat(frameSetName), null);
        } else {
            map.put(frameSetName, Long.valueOf(System.currentTimeMillis()));
        }
    }
}

package f93;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import yy0.i0;

/* loaded from: classes9.dex */
public final class b extends i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final b f227520a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f227521b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static String f227522c = "MicroMsg.MultiTaskDailyReporter";

    /* renamed from: d, reason: collision with root package name */
    public static int f227523d = 34575;

    /* renamed from: e, reason: collision with root package name */
    public static String f227524e = "MultiTaskEntranceExpose";

    /* renamed from: f, reason: collision with root package name */
    public static r4 f227525f;

    /* renamed from: g, reason: collision with root package name */
    public static long f227526g;

    static {
        r4 r4VarH = r4.H("multitask_report_storage");
        o.f(r4VarH, "getMMKV(...)");
        f227525f = r4VarH;
        long j16 = 60;
        f227526g = 6 * j16 * 1000 * j16;
    }

    @Override // yy0.i0
    public String getEventId() {
        return f227524e;
    }

    @Override // yy0.i0
    public r4 getMmkv() {
        return f227525f;
    }

    @Override // yy0.i0
    public long getReportIntervalTimeMs() {
        return f227526g;
    }

    @Override // yy0.i0
    public int getRouteRule() {
        return f227523d;
    }

    @Override // yy0.i0
    public String getTAG() {
        return f227522c;
    }

    @Override // yy0.i0
    public Map onReportParams() {
        return f227521b;
    }

    @Override // yy0.i0
    public void realReport() {
        m2.j(f227522c, "realReport", null);
        ((kq1.a) ((v) n0.c(v.class))).lc(f227524e, f227521b, f227523d);
    }

    @Override // yy0.i0
    public void setEventId(String str) {
        o.g(str, "<set-?>");
        f227524e = str;
    }

    @Override // yy0.i0
    public void setMmkv(r4 r4Var) {
        o.g(r4Var, "<set-?>");
        f227525f = r4Var;
    }

    @Override // yy0.i0
    public void setReportIntervalTimeMs(long j16) {
        f227526g = j16;
    }

    @Override // yy0.i0
    public void setRouteRule(int i16) {
        f227523d = i16;
    }

    @Override // yy0.i0
    public void setTAG(String str) {
        o.g(str, "<set-?>");
        f227522c = str;
    }
}

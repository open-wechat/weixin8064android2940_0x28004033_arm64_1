package o44;

import com.tencent.mm.sdk.platformtools.r4;
import l44.a0;
import yy0.i0;

/* loaded from: classes9.dex */
public final class e extends i0 {

    /* renamed from: e */
    public static long f316471e;

    /* renamed from: a */
    public static final e f316467a = new e();

    /* renamed from: b */
    public static String f316468b = "MicroMsg.SysSupportTeenModeReporter";

    /* renamed from: c */
    public static String f316469c = "sys_support_teenmode_daily_check";

    /* renamed from: d */
    public static r4 f316470d = r4.H("SysSupportTeenModeReporter");

    /* renamed from: f */
    public static int f316472f = 20917;

    static {
        long j16 = 60;
        f316471e = 12 * j16 * 1000 * j16;
    }

    @Override // yy0.i0
    public String getEventId() {
        return f316469c;
    }

    @Override // yy0.i0
    public r4 getMmkv() {
        return f316470d;
    }

    @Override // yy0.i0
    public long getReportIntervalTimeMs() {
        return f316471e;
    }

    @Override // yy0.i0
    public int getRouteRule() {
        return f316472f;
    }

    @Override // yy0.i0
    public String getTAG() {
        return f316468b;
    }

    @Override // yy0.i0
    public void realReport() {
        a0.getService().m(37);
    }

    @Override // yy0.i0
    public void setEventId(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        f316469c = str;
    }

    @Override // yy0.i0
    public void setMmkv(r4 r4Var) {
        f316470d = r4Var;
    }

    @Override // yy0.i0
    public void setReportIntervalTimeMs(long j16) {
        f316471e = j16;
    }

    @Override // yy0.i0
    public void setRouteRule(int i16) {
        f316472f = i16;
    }

    @Override // yy0.i0
    public void setTAG(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        f316468b = str;
    }
}

package o44;

import com.tencent.mm.sdk.platformtools.r4;
import l44.a0;
import yy0.i0;

/* loaded from: classes9.dex */
public final class f extends i0 {

    /* renamed from: e */
    public static long f316477e;

    /* renamed from: a */
    public static final f f316473a = new f();

    /* renamed from: b */
    public static String f316474b = "MicroMsg.SysTeenModeEnableReporter";

    /* renamed from: c */
    public static String f316475c = "sys_teenmode_enable_daily_check";

    /* renamed from: d */
    public static r4 f316476d = r4.H("SysTeenModeEnableReporter");

    /* renamed from: f */
    public static int f316478f = 20917;

    static {
        long j16 = 60;
        f316477e = 12 * j16 * 1000 * j16;
    }

    @Override // yy0.i0
    public String getEventId() {
        return f316475c;
    }

    @Override // yy0.i0
    public r4 getMmkv() {
        return f316476d;
    }

    @Override // yy0.i0
    public long getReportIntervalTimeMs() {
        return f316477e;
    }

    @Override // yy0.i0
    public int getRouteRule() {
        return f316478f;
    }

    @Override // yy0.i0
    public String getTAG() {
        return f316474b;
    }

    @Override // yy0.i0
    public void realReport() {
        a0.getService().m(34);
    }

    @Override // yy0.i0
    public void setEventId(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        f316475c = str;
    }

    @Override // yy0.i0
    public void setMmkv(r4 r4Var) {
        f316476d = r4Var;
    }

    @Override // yy0.i0
    public void setReportIntervalTimeMs(long j16) {
        f316477e = j16;
    }

    @Override // yy0.i0
    public void setRouteRule(int i16) {
        f316478f = i16;
    }

    @Override // yy0.i0
    public void setTAG(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        f316474b = str;
    }
}

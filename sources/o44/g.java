package o44;

import com.tencent.mm.sdk.platformtools.r4;
import l44.a0;
import yy0.i0;

/* loaded from: classes9.dex */
public final class g extends i0 {

    /* renamed from: e */
    public static long f316483e;

    /* renamed from: a */
    public static final g f316479a = new g();

    /* renamed from: b */
    public static String f316480b = "MicroMsg.TeenModeReporter";

    /* renamed from: c */
    public static String f316481c = "teenmode_enable_daily_check";

    /* renamed from: d */
    public static r4 f316482d = r4.H("TeenModeEnableReporter");

    /* renamed from: f */
    public static int f316484f = 20917;

    static {
        long j16 = 60;
        f316483e = 12 * j16 * 1000 * j16;
    }

    @Override // yy0.i0
    public String getEventId() {
        return f316481c;
    }

    @Override // yy0.i0
    public r4 getMmkv() {
        return f316482d;
    }

    @Override // yy0.i0
    public long getReportIntervalTimeMs() {
        return f316483e;
    }

    @Override // yy0.i0
    public int getRouteRule() {
        return f316484f;
    }

    @Override // yy0.i0
    public String getTAG() {
        return f316480b;
    }

    @Override // yy0.i0
    public void realReport() {
        a0.getService().m(33);
    }

    @Override // yy0.i0
    public void setEventId(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        f316481c = str;
    }

    @Override // yy0.i0
    public void setMmkv(r4 r4Var) {
        f316482d = r4Var;
    }

    @Override // yy0.i0
    public void setReportIntervalTimeMs(long j16) {
        f316483e = j16;
    }

    @Override // yy0.i0
    public void setRouteRule(int i16) {
        f316484f = i16;
    }

    @Override // yy0.i0
    public void setTAG(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        f316480b = str;
    }
}

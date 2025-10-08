package f12;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import nt0.kc;
import wq4.i62;

/* loaded from: classes7.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f225509d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f225510e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f225511f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f225512g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f225513h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f225514i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f225515m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f225516n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f225517o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f225518p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f225519q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f225520r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f225521s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f225522t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(j2 j2Var, long j16, int i16, int i17, int i18, int i19, int i26, int i27, String str, String str2, boolean z16, int i28, long j17, long j18) {
        super(0);
        this.f225509d = j2Var;
        this.f225510e = j16;
        this.f225511f = i16;
        this.f225512g = i17;
        this.f225513h = i18;
        this.f225514i = i19;
        this.f225515m = i26;
        this.f225516n = i27;
        this.f225517o = str;
        this.f225518p = str2;
        this.f225519q = z16;
        this.f225520r = i28;
        this.f225521s = j17;
        this.f225522t = j18;
    }

    @Override // di5.a
    public Object invoke() {
        int iD;
        Long l16 = (Long) this.f225509d.f225529h.get(Long.valueOf(this.f225510e));
        if (l16 == null) {
            l16 = 0L;
        }
        long jLongValue = l16.longValue();
        long jC = kc.c();
        this.f225509d.f225529h.put(Long.valueOf(this.f225510e), Long.valueOf(jC));
        i62 i62Var = new i62();
        long j16 = this.f225521s;
        long j17 = this.f225522t;
        String str = this.f225517o;
        String str2 = this.f225518p;
        int i16 = this.f225511f;
        int i17 = this.f225512g;
        int i18 = this.f225513h;
        int i19 = this.f225514i;
        int i26 = this.f225515m;
        int i27 = this.f225516n;
        i62Var.set(2, Long.valueOf(jLongValue));
        i62Var.set(3, Long.valueOf(jC));
        i62Var.set(0, Long.valueOf(j16));
        i62Var.set(1, Long.valueOf(j17));
        i62Var.set(5, str);
        i62Var.set(4, str2);
        Context context = a3.f181960a;
        if (!nt4.d.f314665h) {
            iD = w4.d(context);
        } else if (nt4.d.f314662e == -100) {
            iD = w4.d(context);
            nt4.d.f314662e = iD;
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new nt4.c(context), "SystemServiceCallingCache-UpdateNetWorkCache");
            com.tencent.mm.sdk.platformtools.m2.j("NetWorkCache", "getIOSNetTypeFromCache, iosNetworkType = " + nt4.d.f314662e, null);
            iD = nt4.d.f314662e;
        }
        i62Var.set(6, Integer.valueOf(iD));
        i62Var.set(13, -1);
        i62Var.set(14, -1);
        i62Var.set(7, Integer.valueOf(i16));
        i62Var.set(8, Integer.valueOf(i17));
        i62Var.set(9, Integer.valueOf(i18));
        i62Var.set(10, Integer.valueOf(i19));
        i62Var.set(11, Integer.valueOf(i26));
        i62Var.set(12, Integer.valueOf(i27));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveQosReportService", "onNetStatus: renderFps=" + this.f225511f + ", videoLightBlockCnt=" + this.f225512g + ", videoMediumBlockCnt=" + this.f225513h + ", videoLargeBlockCnt=" + this.f225514i + ", videoBlockTime=" + this.f225515m + ", avgBitrate=" + this.f225516n + ", startTime=" + jLongValue + ", endTime=" + jC + ", deltaTime=" + (jC - jLongValue) + ", commentScene=" + this.f225517o + ", sessionId=" + this.f225518p + ", network_type=" + i62Var.getInteger(6) + ", isNeedReportCgi=" + this.f225519q + ", qosReportThreshold=" + this.f225520r + ", objectId=" + ah0.v.t(this.f225521s) + ", liveId=" + ah0.v.t(this.f225522t) + ", tickerHashCode=" + this.f225510e, null);
        j2 j2Var = this.f225509d;
        j2Var.getClass();
        ah0.v.V(new c2(j2Var, i62Var, "onNetStatus"));
        return oh5.f0.f319900a;
    }
}

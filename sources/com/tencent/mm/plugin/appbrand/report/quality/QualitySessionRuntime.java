package com.tencent.mm.plugin.appbrand.report.quality;

import android.os.Parcel;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityCloseBeforeReadyStruct;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.AppStartupPerformanceReportBundle;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class QualitySessionRuntime extends QualitySession {
    public boolean A;
    public final AtomicInteger B;
    public final o1 C;
    public m0 D;
    public m0 E;
    public volatile int F;
    public long G;
    public long H;
    public long I;

    /* renamed from: J */
    public volatile WeAppQualityCloseBeforeReadyStruct f83051J;
    public volatile boolean K;
    public volatile boolean L;
    public volatile boolean M;
    public volatile boolean N;
    public Boolean P;

    /* renamed from: p */
    public k6 f83052p;

    /* renamed from: q */
    public long f83053q;

    /* renamed from: r */
    public long f83054r;

    /* renamed from: s */
    public long f83055s;

    /* renamed from: t */
    public long f83056t;

    /* renamed from: u */
    public long f83057u;

    /* renamed from: v */
    public long f83058v;

    /* renamed from: w */
    public volatile AppStartupPerformanceReportBundle f83059w;

    /* renamed from: x */
    public int f83060x;

    /* renamed from: y */
    public final f f83061y;

    /* renamed from: z */
    public final r f83062z;

    public QualitySessionRuntime(Parcel parcel) {
        super(parcel);
        this.f83061y = new f();
        this.f83062z = new r();
        this.B = new AtomicInteger(0);
        this.C = new o1();
        m0 m0Var = m0.CreateOnRuntimeInit;
        this.D = m0Var;
        this.E = m0Var;
        this.F = 4;
        this.G = 0L;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.f83051J = new WeAppQualityCloseBeforeReadyStruct();
        this.f83051J.f59549q = 2L;
        this.f83051J.f59546n = 2L;
        this.f83051J.f59550r = 2L;
    }

    public final long a() {
        int i16;
        int i17 = 2;
        int i18 = this.f83052p.x1() ? 2 : 1;
        m0 m0Var = this.D;
        m0 m0Var2 = m0.PreloadOnProcessCreated;
        m0 m0Var3 = m0.PreloadBeforeRuntimeInit;
        int i19 = m0Var == m0Var2 ? 1 : m0Var == m0Var3 ? 2 : 0;
        if (this.A) {
            i16 = (i18 * 100) + (i19 * 10) + 0;
        } else {
            m0 m0Var4 = this.E;
            if (m0Var4 == m0Var2) {
                i17 = 1;
            } else if (m0Var4 != m0Var3) {
                i17 = 0;
            }
            i16 = (i18 * 100) + (i19 * 10) + i17;
        }
        return i16;
    }

    public long b() {
        int iOrdinal = this.f83052p.M.b().ordinal();
        if (iOrdinal != 1) {
            return (iOrdinal == 2 || iOrdinal == 3) ? 2L : 0L;
        }
        return 1L;
    }

    public synchronized boolean c() {
        Boolean bool = this.P;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}

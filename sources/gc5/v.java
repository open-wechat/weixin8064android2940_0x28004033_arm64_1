package gc5;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import com.tencent.mm.plugin.scanner.model.t2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qbar.ScanIdentifyReportInfo;
import java.util.HashMap;

/* loaded from: classes13.dex */
public final class v implements hc5.a {

    /* renamed from: p, reason: collision with root package name */
    public static final a f237439p = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public int f237440a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f237442c;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.wechat.aff.iam_scan.f0 f237443d;

    /* renamed from: e, reason: collision with root package name */
    public ScanIdentifyReportInfo f237444e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f237445f;

    /* renamed from: g, reason: collision with root package name */
    public long f237446g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f237447h;

    /* renamed from: i, reason: collision with root package name */
    public volatile b f237448i;

    /* renamed from: j, reason: collision with root package name */
    public lc5.e f237449j;

    /* renamed from: l, reason: collision with root package name */
    public long f237451l;

    /* renamed from: m, reason: collision with root package name */
    public hc5.b f237452m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.wechat.aff.iam_scan.s f237453n;

    /* renamed from: b, reason: collision with root package name */
    public b0 f237441b = new b0();

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f237450k = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public final t f237454o = new t(this);

    @Override // hc5.a
    public void a(long j16, com.tencent.wechat.aff.iam_scan.h0 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.wechat.aff.iam_scan.f0 f0Var = this.f237443d;
        if (f0Var != null && j16 == f0Var.f202820d) {
            lc5.e eVar = this.f237449j;
            if (eVar != null) {
                eVar.a(com.tencent.wechat.aff.iam_scan.q.StopSessionFromNative);
            }
            com.tencent.wechat.aff.iam_scan.f0 f0Var2 = this.f237443d;
            if (f0Var2 != null) {
                f0Var2.f202828o = reason;
                com.tencent.wechat.aff.iam_scan.w.f202924b.g(f0Var2);
            }
            this.f237440a = 0;
            this.f237446g = 0L;
            this.f237443d = null;
            this.f237452m = null;
            this.f237448i = null;
            h(new u(this));
        }
    }

    @Override // hc5.a
    public void b(long j16, int i16, t2 sessionInfo, hc5.b decodeCallBack) {
        kotlin.jvm.internal.o.g(sessionInfo, "sessionInfo");
        kotlin.jvm.internal.o.g(decodeCallBack, "decodeCallBack");
        this.f237448i = new b(j16, i16, sessionInfo, decodeCallBack);
        this.f237452m = decodeCallBack;
        com.tencent.wechat.aff.iam_scan.f0 f0Var = new com.tencent.wechat.aff.iam_scan.f0();
        f0Var.f202820d = j16;
        f0Var.f202821e = String.valueOf(sessionInfo.f149707b);
        f0Var.f202822f = sessionInfo.f149706a;
        f0Var.f202823g = System.currentTimeMillis();
        d0 d0Var = d0.F;
        f0Var.f202825i = i16 == 4 ? com.tencent.wechat.aff.iam_scan.e0.SCAN_MERGE : com.tencent.wechat.aff.iam_scan.e0.SCAN;
        f0Var.f202828o = com.tencent.wechat.aff.iam_scan.h0.DEFAULT;
        this.f237443d = f0Var;
        this.f237440a = 0;
        this.f237447h = false;
        this.f237444e = null;
        this.f237446g = 0L;
        m2.j("MicroMsg.AffScanDecodeQueue", "startSession inited: " + this.f237442c + ", session: " + j16 + ", tabType: " + i16 + ", scanUISession: " + sessionInfo.f149707b, null);
        if (!this.f237442c) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            e(context, this.f237441b);
            this.f237445f = true;
            return;
        }
        this.f237453n = new com.tencent.wechat.aff.iam_scan.s(this.f237454o);
        lc5.e eVar = this.f237449j;
        if (eVar != null) {
            eVar.a(com.tencent.wechat.aff.iam_scan.q.StartSessionFromNative);
        }
        com.tencent.wechat.aff.iam_scan.w wVar = com.tencent.wechat.aff.iam_scan.w.f202924b;
        com.tencent.wechat.aff.iam_scan.f0 f0Var2 = this.f237443d;
        com.tencent.wechat.aff.iam_scan.s sVar = this.f237453n;
        kotlin.jvm.internal.o.d(sVar);
        wVar.f(f0Var2, sVar);
        com.tencent.wechat.aff.iam_scan.f0 f0Var3 = this.f237443d;
        zs4.b.g(new h(f0Var3 != null ? f0Var3.f202820d : 0L, this, 0L));
    }

    @Override // hc5.a
    public void c(lc5.e reporter) {
        kotlin.jvm.internal.o.g(reporter, "reporter");
        this.f237449j = reporter;
    }

    @Override // hc5.a
    public int d() {
        return this.f237440a;
    }

    @Override // hc5.a
    public void e(Context context, b0 decoderConfig) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(decoderConfig, "decoderConfig");
        this.f237441b = decoderConfig;
        m mVar = new m(this);
        Boolean bool = lc5.a.f297474a;
        m2.j("MicroMsg.AffScanDecodeQueue", "init soLoaded " + bool + ", inited: " + this.f237442c + ", decoderConfig: " + decoderConfig, null);
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
            mVar.invoke();
        } else if (bool == null || kotlin.jvm.internal.o.b(bool, Boolean.FALSE)) {
            ((rd5.t0) rd5.t0.f344539d).h(new k(mVar), "MicroMsg.AffScanDecodeQueue");
        }
    }

    @Override // hc5.a
    public void f(byte[] previewData, Point resolution, int i16, int i17, Rect cameraRect, Rect cameraRotateRect) {
        kotlin.jvm.internal.o.g(previewData, "previewData");
        kotlin.jvm.internal.o.g(resolution, "resolution");
        kotlin.jvm.internal.o.g(cameraRect, "cameraRect");
        kotlin.jvm.internal.o.g(cameraRotateRect, "cameraRotateRect");
        h(new c(this, previewData, resolution, i16, i17, cameraRect, cameraRotateRect, System.currentTimeMillis()));
    }

    @Override // hc5.a
    public void g(wn3.e eVar) {
    }

    public final void h(final di5.a aVar) {
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable(aVar) { // from class: gc5.n

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f237398d;

            {
                kotlin.jvm.internal.o.g(aVar, "function");
                this.f237398d = aVar;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f237398d.invoke();
            }
        }, "AffScanDecodeQueue");
    }

    @Override // hc5.a
    public void release() {
        lc5.e eVar = this.f237449j;
        if (eVar != null) {
            eVar.a(com.tencent.wechat.aff.iam_scan.q.ReleaseFromNative);
        }
        this.f237449j = null;
        this.f237442c = false;
        com.tencent.wechat.aff.iam_scan.w.f202924b.d();
        try {
            e0.f237327a.clear();
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanCodeNotRecognizeHelper", e16, "resetNoRecognizeCodeStringData", new Object[0]);
        }
    }
}

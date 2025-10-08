package com.tencent.mm.plugin.appbrand.report.quality;

import android.os.Handler;
import android.os.Looper;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public Handler f83206a;

    /* renamed from: e, reason: collision with root package name */
    public volatile Map f83210e;

    /* renamed from: h, reason: collision with root package name */
    public QualitySessionRuntime f83213h;

    /* renamed from: j, reason: collision with root package name */
    public volatile boolean f83215j;

    /* renamed from: k, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.performance.t f83216k;

    /* renamed from: b, reason: collision with root package name */
    public final q f83207b = new q(this, null);

    /* renamed from: c, reason: collision with root package name */
    public final p f83208c = new p(this, null);

    /* renamed from: d, reason: collision with root package name */
    public final o f83209d = new o(this, null);

    /* renamed from: f, reason: collision with root package name */
    public volatile int f83211f = 0;

    /* renamed from: g, reason: collision with root package name */
    public volatile String f83212g = "";

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f83214i = true;

    public static r1 b(QualitySessionRuntime qualitySessionRuntime, n nVar) {
        int stackSize;
        MagicBrush magicBrushY;
        fg.a aVar;
        float fNativeGetCurrentFpsVariance;
        if (qualitySessionRuntime == null) {
            return null;
        }
        k6 k6Var = qualitySessionRuntime.f83052p;
        q1 q1Var = new q1();
        if (nVar == n.Full) {
            fd.a0 a0VarH = fd.b0.INST.h();
            int i16 = a0VarH.f227805a;
            q1Var.f83192i = i16;
            q1Var.f83193j = i16 - qualitySessionRuntime.f83060x;
            q1Var.f83190g = a0VarH.f227806b;
            q1Var.f83191h = a0VarH.f227807c;
            q1Var.f83196m = (int) Math.round(x.INST.f83296d.b());
            q1Var.f83199p = a0VarH.f227808d;
        } else {
            q1Var.f83192i = -1;
            q1Var.f83193j = -1;
            q1Var.f83190g = -1;
            q1Var.f83191h = -1;
            q1Var.f83196m = -1;
            q1Var.f83199p = -1;
        }
        try {
            stackSize = k6Var.f70464e.getStackSize();
        } catch (Exception unused) {
            stackSize = 0;
        }
        q1Var.f83195l = stackSize;
        q1Var.f83194k = (int) (System.currentTimeMillis() - qualitySessionRuntime.f83054r);
        if (qualitySessionRuntime.A) {
            k6 k6Var2 = qualitySessionRuntime.f83052p;
            try {
                magicBrushY = ((hd.a) ((hd.p) ((com.tencent.mm.plugin.appbrand.service.c0) k6Var2.f70473p).H0(hd.p.class))).y();
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandRuntimeEventReporter", e16, "get QualityEvent of WAGame but fail. [%s]", k6Var2);
                magicBrushY = null;
            }
            if (magicBrushY == null) {
                m2.e("MicroMsg.AppBrandRuntimeEventReporter", "buildWAGameQualityEvent find renderer.fps == null", null);
            } else {
                fg.h hVar = magicBrushY.f30024h;
                synchronized (hVar.f228814a) {
                    aVar = hVar.f228816c;
                }
                q1Var.f83184a = Math.round(aVar.f228768a);
                q1Var.f83198o = Math.round(aVar.f228769b);
                fg.h hVar2 = magicBrushY.f30024h;
                synchronized (hVar2.f228814a) {
                    if (hVar2.f228814a.f30017a == 0) {
                        fNativeGetCurrentFpsVariance = -1.0f;
                    } else {
                        MBRuntime mBRuntime = hVar2.f228814a;
                        fNativeGetCurrentFpsVariance = mBRuntime.nativeGetCurrentFpsVariance(mBRuntime.f30017a);
                    }
                }
                q1Var.f83185b = fNativeGetCurrentFpsVariance;
                q1Var.f83188e = magicBrushY.f30024h.b();
                q1Var.f83189f = magicBrushY.f30024h.e();
                q1Var.f83187d = magicBrushY.f30024h.d();
                q1Var.f83186c = qualitySessionRuntime.C.f83174a;
                q1Var.f83197n = 1;
                q1Var.f83200q = 1;
                fg.f fVarA = magicBrushY.f30024h.a();
                q1Var.f83201r = fVarA.f228798a;
                q1Var.f83202s = fVarA.f228799b;
                q1Var.f83203t = fVarA.f228800c;
                q1Var.f83204u = fVarA.f228801d;
                q1Var.f83205v = Math.round(fVarA.f228802e * 10000.0f);
            }
        } else {
            com.tencent.mm.plugin.appbrand.performance.t tVar = qualitySessionRuntime.f83062z.f83216k;
            q1Var.f83184a = tVar != null ? (int) (tVar.f82288m + 0.5d) : 0;
        }
        return new r1(q1Var, null);
    }

    public final void a(QualitySessionRuntime qualitySessionRuntime, r1 r1Var) {
        if (qualitySessionRuntime == null || r1Var == null) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(qualitySessionRuntime == null);
            objArr[1] = Boolean.valueOf(r1Var == null);
            m2.j("MicroMsg.AppBrandRuntimeEventReporter", "addNewReportData:session null [%b], event null [%b]", objArr);
            return;
        }
        r1Var.f83254x = qualitySessionRuntime.f83042d;
        r1Var.f83253w = 0;
        r1Var.B = this.f83211f;
        r1Var.E = 0;
        r1Var.G = 0;
        r1Var.F = 0;
        r1Var.f83256z = this.f83212g;
        r1Var.A = qualitySessionRuntime.f83052p.f79153a2;
    }

    public void c(QualitySessionRuntime qualitySessionRuntime, int i16, n nVar, boolean z16) {
        this.f83213h = qualitySessionRuntime;
        if (this.f83206a == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            this.f83206a = handler;
            long j16 = i16 * 1000;
            q qVar = this.f83207b;
            qVar.f83178d = j16;
            qVar.f83179e = nVar;
            qVar.f83180f = z16;
            handler.post(qVar);
        }
        com.tencent.mm.plugin.appbrand.performance.t tVar = new com.tencent.mm.plugin.appbrand.performance.t();
        this.f83216k = tVar;
        tVar.f82285g = 200L;
        tVar.f82287i = null;
        tVar.a();
    }
}

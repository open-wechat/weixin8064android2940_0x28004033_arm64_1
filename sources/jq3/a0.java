package jq3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.shake.ui.ShakeReportUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qafpapi.QAFPNative;
import java.util.ArrayList;
import java.util.List;
import nt0.n8;

/* loaded from: classes15.dex */
public class a0 extends eq3.z {

    /* renamed from: h, reason: collision with root package name */
    public static boolean f282198h;

    /* renamed from: i, reason: collision with root package name */
    public static boolean f282199i;

    /* renamed from: e, reason: collision with root package name */
    public final Context f282200e;

    /* renamed from: f, reason: collision with root package name */
    public final f f282201f;

    /* renamed from: g, reason: collision with root package name */
    public long f282202g;

    public a0(Context context, eq3.x xVar) {
        super(xVar);
        this.f282201f = new f();
        this.f282200e = context;
        f282199i = false;
    }

    @Override // eq3.z
    public void a() {
        this.f223185d = null;
        this.f282201f.c();
        if (f282199i) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f282202g;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(10987, 1, "", 2, Integer.valueOf((int) jCurrentTimeMillis));
            g0Var.B(835L, 1L, 1L);
            f282199i = false;
        }
    }

    @Override // eq3.z
    public void b() {
        boolean z16;
        if (f282198h) {
            return;
        }
        f fVar = this.f282201f;
        synchronized (fVar.f282233n) {
            if (!fVar.f282240u) {
                int iQAFPInit = QAFPNative.QAFPInit();
                if (iQAFPInit >= 0) {
                    fVar.f282240u = true;
                }
                z16 = iQAFPInit >= 0;
            }
        }
        if (z16) {
            f282198h = true;
        } else {
            m2.e("Micromsg.ShakeTVService", "init MusicFingerPrintRecorder false", null);
        }
    }

    @Override // eq3.z
    public void c() {
    }

    @Override // eq3.z
    public void d() {
    }

    @Override // eq3.z
    public void e() {
        if (this.f223185d == null) {
            m2.s("Micromsg.ShakeTVService", "shakeGetListener == null", null);
            return;
        }
        if (!(this.f282200e instanceof Activity)) {
            m2.e("Micromsg.ShakeTVService", "context not an Activity", null);
            ((ShakeReportUI) this.f223185d).R6(new ArrayList(), 0L);
            return;
        }
        f282199i = true;
        this.f282202g = System.currentTimeMillis();
        f fVar = this.f282201f;
        s sVar = new s() { // from class: jq3.a0$$a
            /* JADX WARN: Failed to find 'out' block for switch in B:51:0x016c. Please report as an issue. */
            /* JADX WARN: Removed duplicated region for block: B:234:0x060c  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01e1  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0216  */
            @Override // jq3.s
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void a(wq4.yf5 r27, long r28, boolean r30) {
                /*
                    Method dump skipped, instructions count: 1666
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: jq3.a0$$a.a(wq4.yf5, long, boolean):void");
            }
        };
        fVar.c();
        synchronized (fVar.f282233n) {
            fVar.f282239t = QAFPNative.QAFPGetVersion();
        }
        synchronized (fVar.f282233n) {
            if (!fVar.f282240u) {
                if (QAFPNative.QAFPInit() >= 0) {
                    fVar.f282240u = true;
                }
            }
        }
        fVar.f282230h = 408;
        fVar.f282234o = sVar;
        fVar.f282237r = false;
        fVar.f282236q = false;
        fVar.f282231i = false;
        fVar.f282243x = false;
        n8.e().a(367, fVar);
        n8.e().a(408, fVar);
        boolean z16 = x8.f182599a;
        fVar.f282238s = (int) System.currentTimeMillis();
        wk.w wVar = new wk.w(8000, 1, 4);
        fVar.f282235p = wVar;
        wVar.f392685m = -19;
        wVar.f392697y = fVar.f282244y;
        if (wVar.k()) {
            synchronized (fVar.f282233n) {
                int iQAFPReset = QAFPNative.QAFPReset();
                if (iQAFPReset < 0) {
                    m2.e("MicroMsg.MusicFingerPrintRecorder", "init failed QAFPReset:%d clientid:%d", Integer.valueOf(iQAFPReset), Integer.valueOf(fVar.f282238s));
                    fVar.b();
                } else {
                    fVar.f282229g = System.currentTimeMillis();
                    fVar.f282241v = System.currentTimeMillis();
                    fVar.f282242w = 0;
                }
            }
        } else {
            m2.e("MicroMsg.MusicFingerPrintRecorder", "start record failed", null);
            fVar.b();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(835L, 5L, 1L);
    }

    public final void f(List list, long j16) {
        eq3.x xVar = this.f223185d;
        if (xVar != null) {
            ((ShakeReportUI) xVar).R6(list, j16);
        }
    }
}

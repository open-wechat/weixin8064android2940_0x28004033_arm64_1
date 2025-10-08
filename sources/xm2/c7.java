package xm2;

import com.tencent.mm.plugin.finder.video.FinderVLogCompositionPlayView;

/* loaded from: classes13.dex */
public final class c7 implements p65.a {

    /* renamed from: d, reason: collision with root package name */
    public long f424852d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderVLogCompositionPlayView f424853e;

    public c7(FinderVLogCompositionPlayView finderVLogCompositionPlayView) {
        this.f424853e = finderVLogCompositionPlayView;
    }

    @Override // p65.a
    public void a(long j16) {
        FinderVLogCompositionPlayView finderVLogCompositionPlayView = this.f424853e;
        pa lifecycle = finderVLogCompositionPlayView.getLifecycle();
        if (lifecycle != null) {
            lifecycle.s(finderVLogCompositionPlayView.B, j16 - finderVLogCompositionPlayView.getPlayStart(), finderVLogCompositionPlayView.getVideoDurationMs());
        }
        long j17 = this.f424852d;
        if (j17 == -1 || j16 - j17 > 1000 || j16 < j17) {
            pa lifecycle2 = finderVLogCompositionPlayView.getLifecycle();
            if (lifecycle2 != null) {
                pa.e(lifecycle2, finderVLogCompositionPlayView.B, (int) ((j16 - finderVLogCompositionPlayView.getPlayStart()) / 1000), finderVLogCompositionPlayView.getVideoDuration(), null, 8, null);
            }
            this.f424852d = j16;
        }
        if (finderVLogCompositionPlayView.getVideoDurationMs() <= 0 || j16 <= 0 || finderVLogCompositionPlayView.getVideoDurationMs() - j16 > 500 || finderVLogCompositionPlayView.D || !finderVLogCompositionPlayView.f199977n) {
            return;
        }
        pa lifecycle3 = finderVLogCompositionPlayView.getLifecycle();
        if (lifecycle3 != null) {
            lifecycle3.E(finderVLogCompositionPlayView.B);
        }
        finderVLogCompositionPlayView.D = true;
    }

    @Override // p65.a
    public void f() {
        FinderVLogCompositionPlayView finderVLogCompositionPlayView = this.f424853e;
        com.tencent.mm.pluginsdk.ui.h1 h1Var = finderVLogCompositionPlayView.f122910y;
        if (h1Var != null) {
            h1Var.M(finderVLogCompositionPlayView.f122911z, finderVLogCompositionPlayView.A, "", -1, -1);
        }
    }

    @Override // p65.a
    public void g() {
        FinderVLogCompositionPlayView finderVLogCompositionPlayView = this.f424853e;
        com.tencent.mm.pluginsdk.ui.h1 h1Var = finderVLogCompositionPlayView.f122910y;
        if (h1Var != null) {
            h1Var.F(finderVLogCompositionPlayView.f122911z, finderVLogCompositionPlayView.A);
        }
    }

    @Override // p65.a
    public void j() {
    }

    @Override // p65.a
    public void r() {
        pa lifecycle;
        FinderVLogCompositionPlayView finderVLogCompositionPlayView = this.f424853e;
        com.tencent.mm.pluginsdk.ui.h1 h1Var = finderVLogCompositionPlayView.f122910y;
        if (h1Var != null) {
            h1Var.k(finderVLogCompositionPlayView.f122911z, finderVLogCompositionPlayView.A);
        }
        if ((finderVLogCompositionPlayView.C || !finderVLogCompositionPlayView.f199977n) && (lifecycle = finderVLogCompositionPlayView.getLifecycle()) != null) {
            lifecycle.x(finderVLogCompositionPlayView.B);
        }
        finderVLogCompositionPlayView.C = false;
        finderVLogCompositionPlayView.D = false;
    }

    @Override // p65.a
    public void x() {
        FinderVLogCompositionPlayView finderVLogCompositionPlayView = this.f424853e;
        finderVLogCompositionPlayView.E = true;
        com.tencent.mm.pluginsdk.ui.h1 h1Var = finderVLogCompositionPlayView.f122910y;
        if (h1Var != null) {
            h1Var.i2(finderVLogCompositionPlayView.f122911z, finderVLogCompositionPlayView.A);
        }
        pa lifecycle = finderVLogCompositionPlayView.getLifecycle();
        if (lifecycle != null) {
            lifecycle.C(finderVLogCompositionPlayView.B, 0L);
        }
    }
}

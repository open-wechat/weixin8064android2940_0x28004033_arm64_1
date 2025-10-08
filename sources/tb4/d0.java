package tb4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class d0 implements p65.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f363062d;

    public d0(k0 k0Var) {
        this.f363062d = k0Var;
    }

    @Override // p65.a
    public void a(long j16) {
        for (z zVar : this.f363062d.f363155p) {
            if (zVar instanceof a0) {
                ((a0) zVar).c(j16);
            }
        }
    }

    @Override // p65.a
    public void f() {
    }

    @Override // p65.a
    public void g() {
        for (z zVar : this.f363062d.f363155p) {
            if (zVar instanceof a0) {
                ((a0) zVar).onFinish();
            }
        }
    }

    @Override // p65.a
    public void j() {
    }

    @Override // p65.b
    public void q() {
        k0 k0Var = this.f363062d;
        VideoCompositionPlayView videoCompositionPlayView = k0Var.f363152m;
        if (videoCompositionPlayView != null && videoCompositionPlayView.isPlaying()) {
            if (k0Var.f363147J == 0) {
                boolean z16 = x8.f182599a;
                k0Var.f363147J = SystemClock.elapsedRealtime();
            }
            com.tencent.mm.plugin.vlog.model.c0 c0Var = k0Var.I;
            if (c0Var.f165502b == 0) {
                boolean z17 = x8.f182599a;
                c0Var.f165502b = SystemClock.elapsedRealtime();
            } else {
                c0Var.f165501a++;
            }
            long j16 = k0Var.f363147J;
            boolean z18 = x8.f182599a;
            if (SystemClock.elapsedRealtime() - j16 >= 1000) {
                if (c0Var.f165501a != 0) {
                    long jElapsedRealtime = (r3 * 1000) / (SystemClock.elapsedRealtime() - c0Var.f165502b);
                }
                int iElapsedRealtime = c0Var.f165501a == 0 ? 0 : (int) ((r3 * 1000) / (SystemClock.elapsedRealtime() - c0Var.f165502b));
                if (iElapsedRealtime > 60) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1468L, 21L);
                } else if (iElapsedRealtime > 40) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1468L, 22L);
                } else if (iElapsedRealtime > 30) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1468L, 23L);
                } else if (iElapsedRealtime > 20) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1468L, 24L);
                } else if (iElapsedRealtime > 10) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1468L, 25L);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1468L, 26L);
                }
                k0Var.f363147J = 0L;
                c0Var.f165502b = 0L;
                c0Var.f165501a = 0;
            }
        }
    }

    @Override // p65.a
    public void r() {
        long j16;
        k0 k0Var = this.f363062d;
        for (z zVar : k0Var.f363155p) {
            if (zVar instanceof a0) {
                ((a0) zVar).h(k0Var.C);
            }
        }
        VideoCompositionPlayView videoCompositionPlayView = k0Var.f363152m;
        if (videoCompositionPlayView != null) {
            j16 = videoCompositionPlayView.getPosition();
        } else {
            com.tencent.mm.plugin.vlog.model.h1 h1Var = k0Var.f363153n;
            j16 = 0 - ((h1Var != null ? h1Var.j() : 0L) / 1000);
        }
        c0 c0Var = k0Var.D;
        if (c0Var != null) {
            c0.b(c0Var, k0Var.E + j16, null, 2, null);
        }
    }

    @Override // p65.a
    public void x() {
        k0 k0Var = this.f363062d;
        VideoCompositionPlayView videoCompositionPlayView = k0Var.f363152m;
        kotlin.jvm.internal.o.e(videoCompositionPlayView, "null cannot be cast to non-null type android.view.View");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(videoCompositionPlayView, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/EditMultiPreviewPlugin$checkInitVideoView$1", "onPlayFirstFrame", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        videoCompositionPlayView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(videoCompositionPlayView, "com/tencent/mm/plugin/vlog/ui/plugin/EditMultiPreviewPlugin$checkInitVideoView$1", "onPlayFirstFrame", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ui3.z.p(k0Var.f289929d, ui3.y.f373251v1, null, 2, null);
    }
}

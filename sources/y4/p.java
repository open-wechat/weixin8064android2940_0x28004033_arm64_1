package y4;

import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import ph5.p0;

/* loaded from: classes14.dex */
public final class p extends o {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(i jankStats, View view, Window window) {
        super(jankStats, view, window);
        kotlin.jvm.internal.o.g(jankStats, "jankStats");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(window, "window");
    }

    @Override // y4.n
    public long b(FrameMetrics metrics) {
        kotlin.jvm.internal.o.g(metrics, "metrics");
        return metrics.getMetric(13);
    }

    @Override // y4.n
    public e c(long j16, long j17, FrameMetrics frameMetrics) {
        kotlin.jvm.internal.o.g(frameMetrics, "frameMetrics");
        long metric = frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
        long j18 = j16 + metric;
        this.f429439h = j18;
        u uVar = this.f429432d.f429442a;
        return new f(j16, metric, frameMetrics.getMetric(6) + metric + frameMetrics.getMetric(7), frameMetrics.getMetric(8) - frameMetrics.getMetric(13), metric > j17, uVar != null ? uVar.c(j16, j18) : p0.f327427d);
    }
}

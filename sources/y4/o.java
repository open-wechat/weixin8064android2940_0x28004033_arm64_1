package y4;

import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;

/* loaded from: classes14.dex */
public class o extends n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(i jankStats, View view, Window window) {
        super(jankStats, view, window);
        kotlin.jvm.internal.o.g(jankStats, "jankStats");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(window, "window");
    }

    @Override // y4.n
    public long d(FrameMetrics frameMetrics) {
        kotlin.jvm.internal.o.g(frameMetrics, "frameMetrics");
        return frameMetrics.getMetric(10);
    }
}

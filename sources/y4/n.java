package y4;

import android.os.Handler;
import android.os.HandlerThread;
import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import ph5.p0;

/* loaded from: classes14.dex */
public class n extends l {

    /* renamed from: j, reason: collision with root package name */
    public static Handler f429435j;

    /* renamed from: e, reason: collision with root package name */
    public final Window f429436e;

    /* renamed from: f, reason: collision with root package name */
    public long f429437f;

    /* renamed from: g, reason: collision with root package name */
    public long f429438g;

    /* renamed from: h, reason: collision with root package name */
    public long f429439h;

    /* renamed from: i, reason: collision with root package name */
    public final Window.OnFrameMetricsAvailableListener f429440i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(i jankStats, View view, Window window) {
        super(jankStats, view);
        kotlin.jvm.internal.o.g(jankStats, "jankStats");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(window, "window");
        this.f429436e = window;
        this.f429440i = new m(this, jankStats);
    }

    @Override // y4.q
    public void a(boolean z16) {
        List list;
        Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener = this.f429440i;
        Window window = this.f429436e;
        if (!z16) {
            a aVar = (a) window.getDecorView().getTag(R.id.jic);
            if (aVar != null && (list = aVar.f429414a) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                arrayList.remove(onFrameMetricsAvailableListener);
                if (arrayList.isEmpty()) {
                    window.removeOnFrameMetricsAvailableListener(aVar);
                    window.getDecorView().setTag(R.id.jic, null);
                }
                aVar.f429414a = arrayList;
            }
            this.f429438g = 0L;
            return;
        }
        if (this.f429438g == 0) {
            a aVar2 = (a) window.getDecorView().getTag(R.id.jic);
            if (aVar2 == null) {
                a aVar3 = new a(new ArrayList());
                if (f429435j == null) {
                    HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                    handlerThread.start();
                    f429435j = new Handler(handlerThread.getLooper());
                }
                window.addOnFrameMetricsAvailableListener(aVar3, f429435j);
                window.getDecorView().setTag(R.id.jic, aVar3);
                aVar2 = aVar3;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(aVar2.f429414a);
            arrayList2.add(onFrameMetricsAvailableListener);
            aVar2.f429414a = arrayList2;
            this.f429438g = System.nanoTime();
        }
    }

    public long b(FrameMetrics metrics) {
        kotlin.jvm.internal.o.g(metrics, "metrics");
        return c.f429415d.a((View) this.f429430b.get());
    }

    public e c(long j16, long j17, FrameMetrics frameMetrics) {
        kotlin.jvm.internal.o.g(frameMetrics, "frameMetrics");
        long metric = frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
        long j18 = j16 + metric;
        this.f429439h = j18;
        u uVar = this.f429432d.f429442a;
        return new e(j16, metric, frameMetrics.getMetric(6) + metric + frameMetrics.getMetric(7), metric > j17, uVar != null ? uVar.c(j16, j18) : p0.f327427d);
    }

    public long d(FrameMetrics frameMetrics) throws IllegalAccessException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(frameMetrics, "frameMetrics");
        Object obj = c.f429416e.get(this.f429431c);
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) obj).longValue();
    }
}

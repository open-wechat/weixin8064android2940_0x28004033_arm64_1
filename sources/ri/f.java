package ri;

import android.view.FrameMetrics;
import android.view.Window;
import android.view.WindowManager;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class f implements Window.OnFrameMetricsAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    public float f346031a;

    /* renamed from: b, reason: collision with root package name */
    public float f346032b;

    /* renamed from: c, reason: collision with root package name */
    public int f346033c;

    /* renamed from: d, reason: collision with root package name */
    public int f346034d;

    /* renamed from: e, reason: collision with root package name */
    public WindowManager.LayoutParams f346035e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f346036f;

    public f(m mVar) {
        this.f346036f = mVar;
        float f16 = m.f346063x;
        this.f346031a = f16;
        this.f346032b = (mVar.f346068i / 60.0f) * f16;
        this.f346033c = -1;
        this.f346034d = -1;
        this.f346035e = null;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i16) {
        this.f346036f.getClass();
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        if (com.tencent.matrix.lifecycle.owners.f0.f34152u) {
            for (int i17 = 0; i17 <= 8; i17++) {
                long metric = frameMetrics.getMetric(i.f346040e[i17]);
                if (metric < 0 || metric >= 4611686018427387903L) {
                    return;
                }
            }
            FrameMetrics frameMetrics2 = new FrameMetrics(frameMetrics);
            if (this.f346035e == null) {
                this.f346035e = window.getAttributes();
            }
            int i18 = this.f346035e.preferredDisplayModeId;
            int i19 = this.f346033c;
            m mVar = this.f346036f;
            if (i18 != i19 || this.f346034d != mVar.f346068i) {
                this.f346033c = i18;
                this.f346034d = mVar.f346068i;
                float fJ = mVar.j(window);
                this.f346031a = fJ;
                this.f346032b = (mVar.f346068i / 60.0f) * fJ;
            }
            long metric2 = frameMetrics2.getMetric(8);
            float f16 = 1.0E9f / this.f346031a;
            float fMax = Math.max(0.0f, (metric2 - f16) / f16);
            m mVar2 = this.f346036f;
            mVar2.f346064e += fMax;
            qi.b bVar = mVar2.f346067h;
            if (bVar != null && fMax >= this.f346032b) {
                ((ml0.d) bVar).a(com.tencent.matrix.lifecycle.owners.f0.f34153v, frameMetrics2, fMax, this.f346031a);
            }
            synchronized (this.f346036f.f346069m) {
                Iterator it = this.f346036f.f346069m.iterator();
                while (it.hasNext()) {
                    ((qi.c) it.next()).a(com.tencent.matrix.lifecycle.owners.f0.f34153v, frameMetrics2, fMax, this.f346031a);
                }
            }
        }
    }
}

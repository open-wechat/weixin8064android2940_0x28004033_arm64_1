package y4;

import android.view.FrameMetrics;
import android.view.Window;

/* loaded from: classes14.dex */
public final class m implements Window.OnFrameMetricsAvailableListener {

    /* renamed from: a */
    public final /* synthetic */ n f429433a;

    /* renamed from: b */
    public final /* synthetic */ i f429434b;

    public m(n nVar, i iVar) {
        this.f429433a = nVar;
        this.f429434b = iVar;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i16) {
        kotlin.jvm.internal.o.d(frameMetrics);
        n nVar = this.f429433a;
        long jMax = Math.max(nVar.d(frameMetrics), nVar.f429439h);
        if (jMax < nVar.f429438g || jMax == nVar.f429437f) {
            return;
        }
        float fB = nVar.b(frameMetrics);
        i iVar = this.f429434b;
        e eVarC = this.f429433a.c(jMax, (long) (fB * iVar.f429429d), frameMetrics);
        eVarC.f429422f = frameMetrics;
        iVar.f429426a.execute(new h(iVar, eVarC));
        nVar.f429437f = jMax;
    }
}

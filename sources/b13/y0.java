package b13;

import com.tencent.mm.plugin.location.ui.impl.TrackPoint;
import com.tencent.mm.plugin.location_soso.ViewManager;

/* loaded from: classes13.dex */
public class y0 implements x03.d0 {

    /* renamed from: a */
    public final /* synthetic */ a1 f11081a;

    public y0(a1 a1Var) {
        this.f11081a = a1Var;
    }

    @Override // x03.d0
    public void a(double d16) {
        TrackPoint trackPoint = this.f11081a.f10960d;
        if (trackPoint != null) {
            trackPoint.f136045g = d16;
            ViewManager viewManager = trackPoint.f136051p;
            if (viewManager != null) {
                viewManager.updateRotation(trackPoint.f136044f, (float) d16);
            }
        }
    }
}

package to0;

import android.graphics.PointF;
import androidx.lifecycle.k0;
import ao0.w;
import com.tencent.maas.moviecomposing.AspectRatio;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import cp0.i1;

/* loaded from: classes6.dex */
public final class i implements k0 {

    /* renamed from: d */
    public final /* synthetic */ u f366126d;

    public i(u uVar) {
        this.f366126d = uVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        w wVar = (w) obj;
        u uVar = this.f366126d;
        ClipSegment clipSegmentE4 = u.e4(uVar);
        if (clipSegmentE4 != null) {
            jq0.g gVar = uVar.I;
            if (gVar != null) {
                PointF pointFO0 = clipSegmentE4.o0();
                kotlin.jvm.internal.o.f(pointFO0, "getLayerScale(...)");
                gVar.f(pointFO0);
            }
            jq0.g gVar2 = uVar.I;
            if (gVar2 != null) {
                PointF pointFL0 = clipSegmentE4.l0();
                kotlin.jvm.internal.o.f(pointFL0, "getLayerNormalizedPosition(...)");
                gVar2.e(pointFL0);
            }
            jq0.g gVar3 = uVar.I;
            if (gVar3 != null) {
                AspectRatio aspectRatioO1 = clipSegmentE4.o1();
                gVar3.f282043d = Float.valueOf(aspectRatioO1 != null ? (float) aspectRatioO1.f29812b : 0.5625f);
                ((jq0.l) gVar3.f282088a).a();
            }
        }
        i1 i1Var = (i1) ((oh5.n) uVar.F).getValue();
        kotlin.jvm.internal.o.d(wVar);
        i1Var.n4(wVar);
    }
}

package to0;

import android.graphics.PointF;
import android.view.MenuItem;
import com.tencent.maas.moviecomposing.AspectRatio;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pq0.a0;
import pq0.v;
import tw4.t4;

/* loaded from: classes6.dex */
public final class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f366128d;

    public k(u uVar) {
        this.f366128d = uVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        v vVar;
        List list;
        a0 a0Var;
        v vVar2;
        List list2;
        int itemId = menuItem.getItemId();
        com.tencent.maas.moviecomposing.d dVar = com.tencent.maas.moviecomposing.d.AspectFit;
        u uVar = this.f366128d;
        if (itemId == 1) {
            a0 a0Var2 = uVar.L3().f348262w;
            if (a0Var2 == null || (vVar = a0Var2.f329777g) == null || (list = vVar.f329857e) == null) {
                return;
            }
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                if (rVar.l()) {
                    Segment segment = rVar.f329847a;
                    ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                    if (clipSegment != null) {
                        Timeline timelineD = clipSegment.D();
                        if (timelineD != null) {
                            ClipSegment.h1(clipSegment, dVar, timelineD);
                        }
                        PointF pointF = new PointF(0.0f, 0.0f);
                        Timeline timelineD2 = clipSegment.D();
                        if (timelineD2 != null) {
                            ElementSegment.Z(clipSegment, pointF, timelineD2);
                        }
                        clipSegment.t0(new PointF(1.0f, 1.0f));
                        jq0.g gVar = uVar.I;
                        if (gVar != null) {
                            PointF pointFL0 = clipSegment.l0();
                            kotlin.jvm.internal.o.f(pointFL0, "getLayerNormalizedPosition(...)");
                            gVar.e(pointFL0);
                        }
                        jq0.g gVar2 = uVar.I;
                        if (gVar2 != null) {
                            PointF pointFO0 = clipSegment.o0();
                            kotlin.jvm.internal.o.f(pointFO0, "getLayerScale(...)");
                            gVar2.f(pointFO0);
                        }
                    }
                }
            }
            uVar.G3().S3();
            return;
        }
        if (itemId != 2 || (a0Var = uVar.L3().f348262w) == null || (vVar2 = a0Var.f329777g) == null || (list2 = vVar2.f329857e) == null) {
            return;
        }
        Iterator it5 = ((ArrayList) list2).iterator();
        while (it5.hasNext()) {
            pq0.r rVar2 = (pq0.r) it5.next();
            if (rVar2.l()) {
                Segment segment2 = rVar2.f329847a;
                ClipSegment clipSegment2 = segment2 instanceof ClipSegment ? (ClipSegment) segment2 : null;
                if (clipSegment2 != null) {
                    AspectRatio aspectRatioO1 = clipSegment2.o1();
                    float f16 = aspectRatioO1 != null ? (float) aspectRatioO1.f29812b : 0.5625f;
                    Timeline timelineI4 = uVar.L3().i4();
                    float fQ = timelineI4 != null ? (float) timelineI4.q() : 0.5625f;
                    float fMax = Math.max(f16, fQ) / Math.min(f16, fQ);
                    Timeline timelineD3 = clipSegment2.D();
                    if (timelineD3 != null) {
                        ClipSegment.h1(clipSegment2, dVar, timelineD3);
                    }
                    PointF pointF2 = new PointF(0.0f, 0.0f);
                    Timeline timelineD4 = clipSegment2.D();
                    if (timelineD4 != null) {
                        ElementSegment.Z(clipSegment2, pointF2, timelineD4);
                    }
                    clipSegment2.t0(new PointF(fMax, fMax));
                    jq0.g gVar3 = uVar.I;
                    if (gVar3 != null) {
                        PointF pointFL02 = clipSegment2.l0();
                        kotlin.jvm.internal.o.f(pointFL02, "getLayerNormalizedPosition(...)");
                        gVar3.e(pointFL02);
                    }
                    jq0.g gVar4 = uVar.I;
                    if (gVar4 != null) {
                        PointF pointFO02 = clipSegment2.o0();
                        kotlin.jvm.internal.o.f(pointFO02, "getLayerScale(...)");
                        gVar4.f(pointFO02);
                    }
                }
            }
        }
        uVar.G3().S3();
    }
}

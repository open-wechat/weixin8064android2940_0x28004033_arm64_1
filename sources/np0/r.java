package np0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.maas.moviecomposing.segments.Segment;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(j2 j2Var) {
        super(1);
        this.f313195d = j2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Segment it = (Segment) obj;
        kotlin.jvm.internal.o.g(it, "it");
        NarrationSegment narrationSegment = (NarrationSegment) it;
        j2 j2Var = this.f313195d;
        j2Var.getClass();
        Timeline timelineD = narrationSegment.D();
        String strN1 = timelineD != null ? NarrationSegment.N1(narrationSegment, timelineD) : null;
        if (strN1 != null) {
            Timeline timelineD2 = narrationSegment.D();
            String strZ1 = timelineD2 != null ? NarrationSegment.z1(narrationSegment, timelineD2) : null;
            if (strZ1 != null && j2Var.B3().W3(qo0.d.f338338q, strN1)) {
                Timeline timelineD3 = narrationSegment.D();
                if (timelineD3 != null) {
                    NarrationSegment.A1(narrationSegment, strN1, strZ1, timelineD3);
                }
                j2Var.B4(narrationSegment, strN1, strZ1);
            }
        }
        return oh5.f0.f319900a;
    }
}

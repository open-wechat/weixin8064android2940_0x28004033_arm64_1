package np0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.maas.moviecomposing.segments.Segment;

/* loaded from: classes6.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f313209e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f313210f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(j2 j2Var, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f313208d = j2Var;
        this.f313209e = h0Var;
        this.f313210f = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pq0.q vm6 = (pq0.q) obj;
        kotlin.jvm.internal.o.g(vm6, "vm");
        NarrationSegment narrationSegment = vm6.f329842q;
        narrationSegment.getClass();
        Timeline timelineD = narrationSegment.D();
        if (timelineD != null) {
            NarrationSegment.N1(narrationSegment, timelineD);
        }
        vm6.E();
        narrationSegment.getClass();
        Timeline timelineD2 = narrationSegment.D();
        String strN1 = timelineD2 != null ? NarrationSegment.N1(narrationSegment, timelineD2) : null;
        if (strN1 != null) {
            narrationSegment.getClass();
            Timeline timelineD3 = narrationSegment.D();
            String strZ1 = timelineD3 != null ? NarrationSegment.z1(narrationSegment, timelineD3) : null;
            if (strZ1 != null) {
                Segment segment = vm6.f329847a;
                kotlin.jvm.internal.o.e(segment, "null cannot be cast to non-null type com.tencent.maas.moviecomposing.segments.NarrationSegment");
                this.f313208d.B4((NarrationSegment) segment, strN1, strZ1);
                kotlin.jvm.internal.h0 h0Var = this.f313209e;
                if (h0Var.f292782d == null) {
                    h0Var.f292782d = strN1;
                }
                if (!kotlin.jvm.internal.o.b(h0Var.f292782d, strN1)) {
                    this.f313210f.f292771d = true;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

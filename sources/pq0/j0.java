package pq0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.TransitionDesc;
import com.tencent.maas.moviecomposing.segments.TransitionSegment;

/* loaded from: classes6.dex */
public final class j0 extends r {

    /* renamed from: f, reason: collision with root package name */
    public final TransitionSegment f329824f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(TransitionSegment transitionSegment) {
        super(transitionSegment);
        kotlin.jvm.internal.o.g(transitionSegment, "transitionSegment");
        this.f329824f = transitionSegment;
    }

    @Override // pq0.r
    public void n(nq0.b mutationEntry) {
        kotlin.jvm.internal.o.g(mutationEntry, "mutationEntry");
        super.n(mutationEntry);
    }

    public final String o() {
        TransitionDesc transitionDescI = this.f329824f.I();
        if (transitionDescI != null) {
            return transitionDescI.getTransitionID();
        }
        return null;
    }

    public final boolean p() {
        TransitionSegment transitionSegment = this.f329824f;
        transitionSegment.getClass();
        Boolean boolG = Boolean.FALSE;
        Timeline timelineD = transitionSegment.D();
        if (timelineD != null) {
            boolG = TransitionSegment.G(transitionSegment, timelineD);
        }
        return boolG.booleanValue();
    }
}

package cp0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204864d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(pq0.a0 a0Var) {
        super(0);
        this.f204864d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Timeline timelineD;
        Iterator it = ((ArrayList) this.f204864d.f329777g.f329857e).iterator();
        while (it.hasNext()) {
            Segment segment = ((pq0.r) it.next()).f329847a;
            ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            if (clipSegment != null && (timelineD = clipSegment.D()) != null) {
                ClipSegment.n1(clipSegment, timelineD);
            }
        }
        return oh5.f0.f319900a;
    }
}

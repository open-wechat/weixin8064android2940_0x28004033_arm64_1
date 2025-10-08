package cp0;

import android.view.View;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a7 f204776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ConcurrentHashMap f204777e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f204778f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204779g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(a7 a7Var, ConcurrentHashMap concurrentHashMap, i1 i1Var, pq0.a0 a0Var) {
        super(1);
        this.f204776d = a7Var;
        this.f204777e = concurrentHashMap;
        this.f204778f = i1Var;
        this.f204779g = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        a7 a7Var = this.f204776d;
        if (a7Var.getUserActed$plugin_mj_template_release()) {
            for (Map.Entry entry : this.f204777e.entrySet()) {
                MJID mjid = (MJID) entry.getKey();
                double dDoubleValue = ((Number) entry.getValue()).doubleValue();
                pq0.r rVarK = this.f204779g.K(mjid);
                Segment segment = rVarK != null ? rVarK.f329847a : null;
                ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                if (clipSegment != null) {
                    Boolean boolD0 = Boolean.FALSE;
                    Timeline timelineD = clipSegment.D();
                    if (timelineD != null) {
                        boolD0 = ClipSegment.D0(clipSegment, dDoubleValue, timelineD);
                    }
                    boolD0.booleanValue();
                }
            }
        }
        a7Var.H();
        i1 i1Var = this.f204778f;
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new d2(i1Var, null), 3, null);
        return Boolean.TRUE;
    }
}

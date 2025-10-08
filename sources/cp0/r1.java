package cp0;

import android.view.View;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ip0.g f205004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ConcurrentHashMap f205005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f205006f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(ip0.g gVar, ConcurrentHashMap concurrentHashMap, i1 i1Var) {
        super(1);
        this.f205004d = gVar;
        this.f205005e = concurrentHashMap;
        this.f205006f = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pq0.r rVarK;
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        ip0.g gVar = this.f205004d;
        boolean userActed$plugin_mj_template_release = gVar.getUserActed$plugin_mj_template_release();
        i1 i1Var = this.f205006f;
        if (userActed$plugin_mj_template_release) {
            for (Map.Entry entry : this.f205005e.entrySet()) {
                MJID mjid = (MJID) entry.getKey();
                gp0.l lVar = (gp0.l) entry.getValue();
                pq0.a0 a0VarK4 = i1Var.k4();
                Segment segment = (a0VarK4 == null || (rVarK = a0VarK4.K(mjid)) == null) ? null : rVarK.f329847a;
                ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                if (clipSegment != null) {
                    float f16 = lVar.f255118a;
                    Timeline timelineD = clipSegment.D();
                    if (timelineD != null) {
                        ClipSegment.O0(clipSegment, f16, timelineD);
                    }
                    Timeline timelineD2 = clipSegment.D();
                    if (timelineD2 != null) {
                        ClipSegment.R0(clipSegment, lVar.f255119b, timelineD2);
                    }
                    Timeline timelineD3 = clipSegment.D();
                    if (timelineD3 != null) {
                        ClipSegment.S0(clipSegment, lVar.f255120c, timelineD3);
                    }
                    Timeline timelineD4 = clipSegment.D();
                    if (timelineD4 != null) {
                        ClipSegment.j1(clipSegment, lVar.f255121d, timelineD4);
                    }
                    Timeline timelineD5 = clipSegment.D();
                    if (timelineD5 != null) {
                        ClipSegment.l1(clipSegment, lVar.f255122e, timelineD5);
                    }
                    Timeline timelineD6 = clipSegment.D();
                    if (timelineD6 != null) {
                        ClipSegment.N0(clipSegment, lVar.f255123f, timelineD6);
                    }
                }
            }
        }
        gVar.H();
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new q1(i1Var, null), 3, null);
        return Boolean.TRUE;
    }
}

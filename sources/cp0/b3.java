package cp0;

import android.view.View;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f7 f204737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ConcurrentHashMap f204738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f204739f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204740g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(f7 f7Var, ConcurrentHashMap concurrentHashMap, i1 i1Var, pq0.a0 a0Var) {
        super(1);
        this.f204737d = f7Var;
        this.f204738e = concurrentHashMap;
        this.f204739f = i1Var;
        this.f204740g = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f7 f7Var = this.f204737d;
        boolean userActed$plugin_mj_template_release = f7Var.getUserActed$plugin_mj_template_release();
        i1 i1Var = this.f204739f;
        if (userActed$plugin_mj_template_release) {
            for (Map.Entry entry : this.f204738e.entrySet()) {
                MJID mjid = (MJID) entry.getKey();
                oh5.l lVar = (oh5.l) entry.getValue();
                boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
                float fFloatValue = ((Number) lVar.f319908e).floatValue();
                pq0.c cVarX3 = i1Var.L3().X3(mjid);
                if (cVarX3 != null) {
                    ClipSegment clipSegment = cVarX3.f329799p;
                    clipSegment.getClass();
                    Timeline timelineD = clipSegment.D();
                    if (timelineD != null) {
                        ClipSegment.I0(clipSegment, zBooleanValue, timelineD);
                    }
                    cVarX3.B(fFloatValue);
                }
            }
        }
        v3.a(this.f204740g, i1Var);
        f7Var.H();
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new a3(i1Var, null), 3, null);
        return Boolean.TRUE;
    }
}

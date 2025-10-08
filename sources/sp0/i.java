package sp0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import com.tencent.maas.moviecomposing.segments.Segment;
import oh5.f0;
import pq0.k0;
import rq0.k9;
import wq4.a72;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f357840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJID f357841e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f357842f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f357843g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r rVar, MJID mjid, k0 k0Var, MJTimeRange mJTimeRange) {
        super(1);
        this.f357840d = rVar;
        this.f357841e = mjid;
        this.f357842f = k0Var;
        this.f357843g = mJTimeRange;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a72 a72Var = (a72) obj;
        r rVar = this.f357840d;
        if (a72Var == null) {
            Timeline timelineI4 = rVar.L3().i4();
            if (timelineI4 != null) {
                timelineI4.w(this.f357841e);
            }
        } else {
            GeographicInfo geographicInfoB = mr0.h.b(a72Var);
            k0 k0Var = this.f357842f;
            k0Var.x(geographicInfoB);
            k9 k9VarJ3 = rVar.J3();
            Segment segment = k0Var.f329847a;
            k9VarJ3.P3(segment, this.f357843g, new j(segment, rVar));
        }
        return f0.f319900a;
    }
}

package wp0;

import ao0.t;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import com.tencent.maas.moviecomposing.segments.WhenWhereSegment;
import oh5.f0;
import pq0.k0;
import rq0.pb;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f394136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WhenWhereSegment f394137e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(q qVar, WhenWhereSegment whenWhereSegment) {
        super(1);
        this.f394136d = qVar;
        this.f394137e = whenWhereSegment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        GeographicInfo geographicInfo = (GeographicInfo) obj;
        if (geographicInfo != null) {
            q qVar = this.f394136d;
            pb pbVarL3 = qVar.L3();
            WhenWhereSegment whenWhereSegment = this.f394137e;
            MJID mjid = whenWhereSegment.f29972a;
            kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
            k0 k0VarJ4 = pbVarL3.j4(mjid);
            if (k0VarJ4 != null) {
                k0VarJ4.x(geographicInfo);
            }
            c cVar = (c) qVar.f65158w;
            if (cVar != null) {
                GeographicInfo geographicInfoH0 = whenWhereSegment.H0();
                cVar.setWhereText(geographicInfoH0 != null ? geographicInfoH0.getName() : null);
            }
            kotlinx.coroutines.l.d(qVar.getMainScope(), null, null, new g(qVar, null), 3, null);
            MJTimeRange mJTimeRangeB = whenWhereSegment.B();
            kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
            t.a(qVar, mJTimeRangeB);
        }
        return f0.f319900a;
    }
}

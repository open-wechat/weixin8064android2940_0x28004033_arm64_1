package wp0;

import ao0.t;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.WhenWhereSegment;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Calendar;
import java.util.Date;
import pq0.k0;
import rq0.pb;

/* loaded from: classes6.dex */
public final class f implements wy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f394132a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WhenWhereSegment f394133b;

    public f(q qVar, WhenWhereSegment whenWhereSegment) {
        this.f394132a = qVar;
        this.f394133b = whenWhereSegment;
    }

    @Override // wy0.f
    public final void a(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTime(date);
        q qVar = this.f394132a;
        pb pbVarL3 = qVar.L3();
        WhenWhereSegment whenWhereSegment = this.f394133b;
        MJID mjid = whenWhereSegment.f29972a;
        kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
        k0 k0VarJ4 = pbVarL3.j4(mjid);
        if (k0VarJ4 == null) {
            String str = z.f182616a;
            k0VarJ4 = null;
        }
        if (k0VarJ4 == null) {
            return;
        }
        k0VarJ4.y(calendar.getTimeInMillis());
        kotlinx.coroutines.l.d(qVar.getMainScope(), null, null, new e(qVar, null), 3, null);
        MJTimeRange mJTimeRangeB = whenWhereSegment.B();
        kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
        t.a(qVar, mJTimeRangeB);
    }
}

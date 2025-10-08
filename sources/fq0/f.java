package fq0;

import android.content.res.Resources;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ContentDescSegment;
import rq0.pb;

/* loaded from: classes6.dex */
public final class f implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f232724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f232725e;

    public f(r rVar, a aVar) {
        this.f232724d = rVar;
        this.f232725e = aVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        ClipSegment clipSegment;
        ContentDescSegment contentDescSegmentH0;
        MJID mjid;
        MJTime mJTime = (MJTime) obj;
        r rVar = this.f232724d;
        pb pbVarL3 = rVar.L3();
        kotlin.jvm.internal.o.d(mJTime);
        pq0.c cVarY3 = pbVarL3.Y3(mJTime);
        Object obj2 = cVarY3 != null ? cVarY3.f329847a : null;
        ClipSegment clipSegment2 = obj2 instanceof ClipSegment ? (ClipSegment) obj2 : null;
        if (!kotlin.jvm.internal.o.b(clipSegment2, rVar.H) && clipSegment2 != null) {
            rVar.w4();
            rVar.u4(this.f232725e, clipSegment2);
        }
        if (rVar.G3().d4() || (clipSegment = rVar.H) == null || (contentDescSegmentH0 = clipSegment.h0()) == null || (mjid = contentDescSegmentH0.f29972a) == null) {
            return;
        }
        rq0.u0.c4(rVar.C3(), mjid, false, false, 4, null);
    }
}

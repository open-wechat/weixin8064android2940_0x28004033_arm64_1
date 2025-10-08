package fq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ContentDescSegment;
import java.util.List;
import js0.b4;
import js0.m7;
import rq0.p5;
import rq0.pb;

/* loaded from: classes6.dex */
public final class e implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f232718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f232719e;

    public e(a aVar, r rVar) {
        this.f232718d = aVar;
        this.f232719e = rVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        dq0.b bVarA;
        ContentDescSegment contentDescSegmentH0;
        dq0.e eVar = (dq0.e) obj;
        kotlin.jvm.internal.o.d(eVar);
        this.f232718d.setTextStyleState$plugin_mj_template_release(eVar);
        dq0.m mVar = eVar.f215434c;
        boolean z16 = mVar instanceof dq0.h;
        r rVar = this.f232719e;
        if (z16) {
            kotlinx.coroutines.l.d(rVar.getMainScope(), null, null, new d(rVar, null), 3, null);
            return;
        }
        if (mVar instanceof dq0.i) {
            if (rVar.f232784J.isShowing()) {
                rVar.f232784J.dismiss();
                return;
            }
            return;
        }
        if (mVar instanceof dq0.j) {
            return;
        }
        if (mVar instanceof dq0.k ? true : mVar instanceof dq0.l) {
            ClipSegment clipSegment = rVar.H;
            MJID mjid = (clipSegment == null || (contentDescSegmentH0 = clipSegment.h0()) == null) ? null : contentDescSegmentH0.f29972a;
            dq0.g gVar = eVar.f215433b;
            List list = eVar.f215432a;
            if (mjid == null) {
                dq0.d dVar = (dq0.d) ph5.n0.Y(list, gVar.f215441b);
                if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
                    rVar.r4(dVar);
                    dq0.e eVar2 = (dq0.e) rVar.o4().f271986r.getValue();
                    if (eVar2 != null) {
                        rVar.x4(eVar2);
                    }
                    dq0.e eVar3 = (dq0.e) rVar.o4().f271984p.getValue();
                    if (eVar3 != null) {
                        rVar.A4(eVar3);
                        return;
                    }
                    return;
                }
                return;
            }
            dq0.d dVar2 = (dq0.d) ph5.n0.Y(list, gVar.f215441b);
            if (lo0.i.f298887f == (dVar2 != null ? dVar2.f215429b : null)) {
                String str = dVar2.f215428a.f29674b;
                for (ContentDescSegment contentDescSegment : rVar.L3().V3()) {
                    pb pbVarL3 = rVar.L3();
                    MJID mjid2 = contentDescSegment.f29972a;
                    kotlin.jvm.internal.o.f(mjid2, "getSegmentID(...)");
                    pq0.d dVarA4 = pbVarL3.a4(mjid2);
                    if (dVarA4 != null) {
                        kotlin.jvm.internal.o.d(str);
                        ContentDescSegment contentDescSegment2 = dVarA4.f329801p;
                        contentDescSegment2.getClass();
                        Timeline timelineD = contentDescSegment2.D();
                        String strF0 = timelineD != null ? ContentDescSegment.F0(contentDescSegment2, timelineD) : "";
                        Timeline timelineD2 = contentDescSegment2.D();
                        String strZ0 = timelineD2 != null ? ContentDescSegment.z0(contentDescSegment2, timelineD2) : "";
                        Boolean boolO0 = Boolean.FALSE;
                        Timeline timelineD3 = contentDescSegment2.D();
                        (timelineD3 != null ? ContentDescSegment.N0(contentDescSegment2, str, timelineD3) : boolO0).booleanValue();
                        contentDescSegment2.getClass();
                        Timeline timelineD4 = contentDescSegment2.D();
                        (timelineD4 != null ? ContentDescSegment.B0(contentDescSegment2, strF0, timelineD4) : boolO0).booleanValue();
                        contentDescSegment2.getClass();
                        Timeline timelineD5 = contentDescSegment2.D();
                        if (timelineD5 != null) {
                            boolO0 = ContentDescSegment.O0(contentDescSegment2, strZ0, timelineD5);
                        }
                        boolO0.booleanValue();
                        p5 p5VarE3 = rVar.E3();
                        p5VarE3.getClass();
                        m7 m7Var = (m7) p5VarE3.O3();
                        m7Var.getClass();
                        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new b4(m7Var, str, null), 3, null);
                    }
                }
                ClipSegment clipSegment2 = rVar.H;
                if (clipSegment2 != null) {
                    MJTimeRange mJTimeRangeB = clipSegment2.B();
                    kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
                    ao0.t.a(rVar, mJTimeRangeB);
                }
                dq0.b bVar = rVar.B;
                if (bVar != null) {
                    kotlin.jvm.internal.o.d(str);
                    bVarA = dq0.b.a(bVar, null, str, null, null, null, 29, null);
                } else {
                    bVarA = null;
                }
                rVar.B = bVarA;
                kotlinx.coroutines.l.d(rVar.getMainScope(), null, null, new p(rVar, null), 3, null);
            }
        }
    }
}

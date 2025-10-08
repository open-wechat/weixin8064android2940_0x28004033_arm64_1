package fq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.mm.ui.widget.dialog.r3;
import js0.f4;
import js0.m7;
import rq0.p5;
import rq0.pb;
import rq0.y8;

/* loaded from: classes6.dex */
public final class g0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f232732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f232733e;

    public g0(a0 a0Var, c1 c1Var) {
        this.f232732d = a0Var;
        this.f232733e = c1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String strM0;
        MovieTitleSegment movieTitleSegmentE4;
        dq0.b bVarA;
        String strP0;
        dq0.e eVar = (dq0.e) obj;
        kotlin.jvm.internal.o.d(eVar);
        this.f232732d.setTextStyleState$plugin_mj_template_release(eVar);
        dq0.m mVar = eVar.f215434c;
        boolean z16 = mVar instanceof dq0.h;
        strM0 = "";
        c1 c1Var = this.f232733e;
        if (z16) {
            r3 r3Var = c1Var.P;
            if (!r3Var.isShowing() && !c1Var.o4().f271973e) {
                iq0.r rVarO4 = c1Var.o4();
                String str = rVarO4.f271975g.f29674b;
                kotlin.jvm.internal.o.f(str, "getMaterialID(...)");
                if (!rVarO4.f271969a.Q3(str)) {
                    r3Var.show();
                }
            }
            MovieTitleSegment movieTitleSegmentE42 = c1Var.L3().e4();
            kotlinx.coroutines.l.d(c1Var.getMainScope(), null, null, new c0(c1Var, movieTitleSegmentE42, null), 3, null);
            if (movieTitleSegmentE42 != null && (strP0 = movieTitleSegmentE42.P0()) != null) {
                strM0 = strP0;
            }
            c1Var.k4(strM0);
            MJTime mJTimeA = movieTitleSegmentE42 != null ? !movieTitleSegmentE42.B().containsTime(c1Var.G3().Y3()) ? movieTitleSegmentE42.A() : MJTime.InvalidTime : MJTime.ZeroTime;
            if (mJTimeA.isNumeric()) {
                y8 y8VarG3 = c1Var.G3();
                kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
                y8VarG3.h4(mJTimeA, true, 0L);
            }
            c1Var.L = true;
            return;
        }
        if (mVar instanceof dq0.i) {
            if (c1Var.P.isShowing()) {
                c1Var.P.dismiss();
                return;
            }
            return;
        }
        if (((mVar instanceof dq0.l) || (mVar instanceof dq0.k)) && (movieTitleSegmentE4 = c1Var.L3().e4()) != null) {
            pb pbVarL3 = c1Var.L3();
            MJID mjid = movieTitleSegmentE4.f29972a;
            kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
            pq0.l lVarF4 = pbVarL3.f4(mjid);
            if (lVarF4 == null) {
                return;
            }
            dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
            if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
                String str2 = dVar.f215428a.f29674b;
                dq0.b bVar = c1Var.B;
                if (bVar != null) {
                    kotlin.jvm.internal.o.d(str2);
                    bVarA = dq0.b.a(bVar, null, str2, null, null, null, 29, null);
                } else {
                    bVarA = null;
                }
                c1Var.B = bVarA;
                kotlin.jvm.internal.o.d(str2);
                MovieTitleSegment movieTitleSegment = lVarF4.f329826p;
                movieTitleSegment.getClass();
                Timeline timelineD = movieTitleSegment.D();
                String strW0 = timelineD != null ? MovieTitleSegment.w0(movieTitleSegment, timelineD) : "";
                Timeline timelineD2 = movieTitleSegment.D();
                strM0 = timelineD2 != null ? MovieTitleSegment.M0(movieTitleSegment, timelineD2) : "";
                Boolean boolB0 = Boolean.FALSE;
                Timeline timelineD3 = movieTitleSegment.D();
                (timelineD3 != null ? MovieTitleSegment.O0(movieTitleSegment, str2, timelineD3) : boolB0).booleanValue();
                lVarF4.x(strW0);
                movieTitleSegment.getClass();
                Timeline timelineD4 = movieTitleSegment.D();
                if (timelineD4 != null) {
                    boolB0 = MovieTitleSegment.B0(movieTitleSegment, strM0, timelineD4);
                }
                boolB0.booleanValue();
                c1Var.J3().Q3(movieTitleSegmentE4, null);
                p5 p5VarE3 = c1Var.E3();
                p5VarE3.getClass();
                m7 m7Var = (m7) p5VarE3.O3();
                m7Var.getClass();
                kotlinx.coroutines.l.d(m7Var.ga(), null, null, new f4(m7Var, str2, null), 3, null);
            }
        }
    }
}

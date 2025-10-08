package ep0;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.base.Rect2;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.AspectRatio;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.crop.CropMaterialTimelineView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.q2;
import rq0.c5;

/* loaded from: classes6.dex */
public final class g0 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {
    public MJID A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final RectF G;
    public MJTime H;
    public final oh5.g I;

    /* renamed from: J, reason: collision with root package name */
    public float f222592J;
    public final PointF K;
    public final PointF L;
    public Rect2 M;
    public q2 N;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f222593y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f222594z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f222593y = oh5.h.a(new k(this));
        this.f222594z = oh5.h.a(new e0(this));
        this.B = oh5.h.a(new t(this));
        this.C = oh5.h.a(new g(this));
        this.D = oh5.h.a(new d0(this));
        this.E = oh5.h.a(new b0(this));
        this.F = oh5.h.a(new f0(this));
        this.G = new RectF();
        MJTime ZeroTime = MJTime.ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        this.H = ZeroTime;
        this.I = oh5.h.a(new i(this));
        this.f222592J = 1.0f;
        this.K = new PointF(1.0f, 1.0f);
        this.L = new PointF(1.0f, 1.0f);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        d dVar = new d(getActivity());
        dVar.I(new u(this), new v(this));
        return dVar;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) {
        pq0.a0 a0Var;
        d panel = (d) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        MJID mjid = (MJID) com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.P3(this, "KEY_TARGET_SEGMENT_ID", null, 2, null);
        if (mjid == null) {
            return;
        }
        this.A = mjid;
        MJTime mJTime = (MJTime) com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.P3(this, "KEY_ENTER_TIME_IN_TIMELINE", null, 2, null);
        if (mJTime == null) {
            return;
        }
        this.H = mJTime;
        ClipSegment clipSegmentM4 = m4();
        if (clipSegmentM4 == null || (a0Var = L3().f348262w) == null) {
            return;
        }
        MJTime mJTime2 = this.H;
        MJTime mJTimeSub = clipSegmentM4.B().getEndTime().sub(new MJTime(1L));
        kotlin.jvm.internal.o.f(mJTimeSub, "sub(...)");
        this.H = ao0.v.b(mJTime2, mJTimeSub);
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.b(panel, panel.getBtnReset$plugin_mj_template_release(), Integer.valueOf(is4.a.h(getContext(), R.dimen.f36462bl)));
        this.L.set(j4().getScaleX(), j4().getScaleY());
        this.K.set(l4().getScaleX(), l4().getScaleY());
        f4(j4());
        jq0.n nVarO4 = i4().o4();
        jq0.q qVar = jq0.q.f282086h;
        nVarO4.c(qVar);
        i4().o4().b(jq0.q.f282084f);
        i4().o4().b(qVar);
        i4().o4().f282076e.f282070a.f282072a.requestLayout();
        this.N = kotlinx.coroutines.l.d(getMainScope(), null, null, new f(this, clipSegmentM4, null), 3, null);
        jq0.n nVarO42 = i4().o4();
        x xVar = new x(this, clipSegmentM4);
        nVarO42.getClass();
        nVarO42.f282072a.post(new jq0.m(xVar));
        this.M = clipSegmentM4.q1();
        CropMaterialTimelineView timelineView$plugin_mj_template_release = panel.getTimelineView$plugin_mj_template_release();
        if (timelineView$plugin_mj_template_release.getWidth() <= 0) {
            timelineView$plugin_mj_template_release.getViewTreeObserver().addOnGlobalLayoutListener(new s(timelineView$plugin_mj_template_release, this, a0Var, clipSegmentM4));
        } else {
            q4(timelineView$plugin_mj_template_release, a0Var, clipSegmentM4);
        }
        a0Var.f329795y.observe(Q3(), new l(panel.getTimelineView$plugin_mj_template_release()));
        panel.getBtnReset$plugin_mj_template_release().setOnClickListener(new y(this));
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void Y3() {
        jq0.b bVarH4 = h4();
        bVarH4.f282031i = jq0.a.f282022e;
        ((jq0.l) bVarH4.f282088a).a();
        m2.j("CropMaterialReferenceDrawer", "endTrackingSafeArea: ", null);
        i4().o4().c(jq0.q.f282084f);
        i4().l4().setVisibility(8);
        jq0.p pVarG4 = g4();
        pVarG4.f282081c = jq0.o.f282078e;
        ((jq0.l) pVarG4.f282088a).a();
        PointF pointF = new PointF(i4().r4().getWidth(), i4().r4().getHeight());
        mr0.b.b(j4(), (p4().getWidth() * 1.0f) / p4().getHeight(), pointF.x, pointF.y);
        FrameLayout frameLayoutJ4 = j4();
        PointF pointF2 = this.L;
        frameLayoutJ4.setScaleX(pointF2.x);
        j4().setScaleY(pointF2.y);
        j4().requestLayout();
        PointF pointF3 = new PointF(i4().r4().getWidth(), i4().r4().getHeight());
        p4().setScaleX(1.0f);
        p4().setScaleY(1.0f);
        p4().setTranslationX(0.0f);
        p4().setTranslationY(0.0f);
        mr0.b.b(l4(), (p4().getWidth() * 1.0f) / p4().getHeight(), pointF3.x, pointF3.y);
        FrameLayout frameLayoutL4 = l4();
        PointF pointF4 = this.K;
        frameLayoutL4.setScaleX(pointF4.x);
        l4().setScaleY(pointF4.y);
        kotlinx.coroutines.l.d(getMainScope(), null, null, new j(this, new a0(this), null), 3, null);
        this.A = null;
    }

    public final void e4() {
        long jO4 = o4();
        float f16 = 2;
        float fB = (z1.k.b(jO4) * (p4().getScaleY() - this.f222592J)) / f16;
        float fD = (z1.k.d(jO4) * (p4().getScaleX() - this.f222592J)) / f16;
        float translationY = p4().getTranslationY();
        float f17 = -fB;
        if (translationY < f17) {
            translationY = f17;
        }
        if (translationY <= fB) {
            fB = translationY;
        }
        float translationX = p4().getTranslationX();
        float f18 = -fD;
        if (translationX < f18) {
            translationX = f18;
        }
        if (translationX <= fD) {
            fD = translationX;
        }
        this.G.set((k4().centerX() - ((z1.k.d(jO4) * p4().getScaleX()) / f16)) + fD, (k4().centerY() - ((z1.k.b(jO4) * p4().getScaleY()) / f16)) + fB, k4().centerX() + ((z1.k.d(jO4) * p4().getScaleX()) / f16) + fD, k4().centerY() + ((z1.k.b(jO4) * p4().getScaleY()) / f16) + fB);
        p4().animate().setUpdateListener(new e(this)).translationX(fD).translationY(fB).setDuration(300L).start();
    }

    public final void f4(View view) {
        PointF pointF;
        d dVar = (d) this.f65158w;
        if (dVar != null) {
            int panelHeight = dVar.getPanelHeight();
            FrameLayout frameLayoutR4 = i4().r4();
            pointF = new PointF(frameLayoutR4.getWidth(), (((frameLayoutR4.getHeight() * 1.0f) + ((rq0.h) N3(rq0.h.class)).f347983w) - panelHeight) - M3().S3());
        } else {
            pointF = new PointF();
        }
        float f16 = pointF.x;
        float f17 = pointF.y;
        mr0.b.b(view, f16 / f17, f16, f17);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.requestLayout();
    }

    public final jq0.p g4() {
        return (jq0.p) i4().o4().a(jq0.q.f282086h);
    }

    public final jq0.b h4() {
        return (jq0.b) i4().o4().a(jq0.q.f282084f);
    }

    public final c5 i4() {
        return (c5) ((oh5.n) this.B).getValue();
    }

    public final FrameLayout j4() {
        return (FrameLayout) ((oh5.n) this.E).getValue();
    }

    public final RectF k4() {
        return h4().f282027e;
    }

    public final FrameLayout l4() {
        return (FrameLayout) ((oh5.n) this.D).getValue();
    }

    public final ClipSegment m4() {
        MJID mjid = this.A;
        if (mjid == null) {
            return null;
        }
        Segment segmentT3 = L3().T3(mjid);
        if (segmentT3 instanceof ClipSegment) {
            return (ClipSegment) segmentT3;
        }
        return null;
    }

    public final float n4() {
        xo0.b bVar;
        com.tencent.maas.moviecomposing.c cVar;
        Float fA;
        pq0.a0 a0Var = L3().f348262w;
        if (a0Var == null || (bVar = a0Var.f329783m) == null || (cVar = bVar.f425691a) == null || (fA = mr0.b.a(cVar)) == null) {
            return 0.5625f;
        }
        return fA.floatValue();
    }

    public final long o4() {
        ClipSegment clipSegmentM4 = m4();
        if (clipSegmentM4 != null) {
            AspectRatio aspectRatioO1 = clipSegmentM4.o1();
            Float fValueOf = aspectRatioO1 != null ? Float.valueOf((float) aspectRatioO1.f29812b) : null;
            if (fValueOf != null) {
                float fFloatValue = fValueOf.floatValue();
                if (fFloatValue > n4()) {
                    float width = p4().getWidth();
                    return z1.l.a(width, width / fFloatValue);
                }
                float height = p4().getHeight();
                return z1.l.a(fFloatValue * height, height);
            }
        }
        return z1.k.f441025b;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        if (R3()) {
            kotlinx.coroutines.l.d(getMainScope(), null, null, new j(this, null, null), 3, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        ClipSegment clipSegmentM4 = m4();
        if (clipSegmentM4 != null) {
            this.N = kotlinx.coroutines.l.d(getMainScope(), null, null, new f(this, clipSegmentM4, null), 3, null);
        }
    }

    public final ViewGroup p4() {
        return (ViewGroup) ((oh5.n) this.F).getValue();
    }

    public final void q4(CropMaterialTimelineView cropMaterialTimelineView, pq0.a0 a0Var, ClipSegment clipSegment) {
        oh5.g gVar = this.f222593y;
        mq0.j jVar = new mq0.j(x3.d.a(((Number) ((oh5.n) gVar).getValue()).intValue(), ((Number) ((oh5.n) this.f222594z).getValue()).intValue(), ((Number) ((oh5.n) gVar).getValue()).intValue(), 0), is4.a.h(getContext(), R.dimen.f36526d7));
        cropMaterialTimelineView.setTargetSegment$plugin_mj_template_release(clipSegment);
        cropMaterialTimelineView.b(a0Var, jVar, getMainScope());
        cropMaterialTimelineView.setScrollTimeChangedListener(new o(clipSegment, this, a0Var, cropMaterialTimelineView));
        cropMaterialTimelineView.setScrollStateChangeListener(new r(this));
        MJID mjid = clipSegment.f29972a;
        kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
        cropMaterialTimelineView.n(mjid, this.H);
        d dVar = (d) this.f65158w;
        if (dVar != null) {
            MJTime mJTimeSub = this.H.sub(clipSegment.A());
            kotlin.jvm.internal.o.f(mJTimeSub, "sub(...)");
            dVar.K(mJTimeSub);
        }
    }

    public final void r4() {
        p4().animate().scaleX(this.f222592J).scaleY(this.f222592J).setUpdateListener(new c0(this)).translationX(0.0f).translationY(0.0f).setDuration(300L).start();
        this.G.set(k4());
    }

    public final void s4() {
        long jO4 = o4();
        float x16 = p4().getX() + (p4().getWidth() / 2.0f);
        float y16 = p4().getY() + (p4().getHeight() / 2.0f);
        float fD = z1.k.d(jO4) * p4().getScaleX();
        float fB = z1.k.b(jO4) * p4().getScaleY();
        jq0.b bVarH4 = h4();
        float f16 = 2;
        float f17 = fD / f16;
        float f18 = fB / f16;
        bVarH4.f282028f.set(x16 - f17, y16 - f18, x16 + f17, y16 + f18);
        ((jq0.l) bVarH4.f282088a).a();
    }
}

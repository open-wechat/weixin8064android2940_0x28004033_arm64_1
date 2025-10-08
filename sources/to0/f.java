package to0;

import android.graphics.PointF;
import android.graphics.Rect;
import android.widget.FrameLayout;
import ao0.j0;
import com.tencent.maas.base.Rect2;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import ep0.h0;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class f extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f366121a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public final Rect2 f366122b = new Rect2(new Vec2(0.0f, 0.0f), new Vec2(0.0f, 0.0f));

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f366123c;

    public f(u uVar) {
        this.f366123c = uVar;
    }

    @Override // mo0.a
    public void a(float f16, float f17) {
        ClipSegment clipSegmentE4;
        String str;
        PointF pointF;
        if (d()) {
            u uVar = this.f366123c;
            PlaybackSession playbackSessionB4 = uVar.G3().b4();
            if (playbackSessionB4 == null || (clipSegmentE4 = u.e4(uVar)) == null) {
                return;
            }
            PointF pointFCalcPoint = playbackSessionB4.calcPoint(clipSegmentE4.m0());
            kotlin.jvm.internal.o.f(pointFCalcPoint, "calcPoint(...)");
            oh5.g gVar = uVar.H;
            float scaleX = (-f16) / ((FrameLayout) ((oh5.n) gVar).getValue()).getScaleX();
            float scaleY = (-f17) / ((FrameLayout) ((oh5.n) gVar).getValue()).getScaleY();
            u.f4(uVar).getHitRect(this.f366121a);
            Rect2 rect2 = this.f366122b;
            rect2.getSize().set(r7.width(), r7.height());
            jq0.g gVar2 = uVar.I;
            if (gVar2 != null) {
                PointF pointFL0 = clipSegmentE4.l0();
                kotlin.jvm.internal.o.f(pointFL0, "getLayerNormalizedPosition(...)");
                float f18 = rect2.getSize().f29312x * 0.5f;
                float f19 = rect2.getSize().f29313y * 0.5f;
                float f26 = pointFL0.x * rect2.getSize().f29312x;
                float f27 = rect2.getSize().f29313y * pointFL0.y;
                float fA = j0.a(f26, f18, scaleX, 30.0f, gVar2.f282052m, new jq0.e(gVar2));
                str = "getLayerNormalizedPosition(...)";
                float fA2 = j0.a(f27, f19, scaleY, 30.0f, gVar2.f282053n, new jq0.f(gVar2));
                pointF = gVar2.f282051l;
                pointF.set(pointFCalcPoint.x + fA, pointFCalcPoint.y + fA2);
                ((jq0.l) gVar2.f282088a).a();
            } else {
                str = "getLayerNormalizedPosition(...)";
                pointF = new PointF();
            }
            PointF pointFCalcRenderCoord = playbackSessionB4.calcRenderCoord(pointF);
            kotlin.jvm.internal.o.f(pointFCalcRenderCoord, "calcRenderCoord(...)");
            Timeline timelineD = clipSegmentE4.D();
            if (timelineD != null) {
                ElementSegment.Z(clipSegmentE4, pointFCalcRenderCoord, timelineD);
            }
            Objects.toString(clipSegmentE4.m0());
            Objects.toString(clipSegmentE4.l0());
            uVar.G3().S3();
            jq0.g gVar3 = uVar.I;
            if (gVar3 != null) {
                PointF pointFL02 = clipSegmentE4.l0();
                kotlin.jvm.internal.o.f(pointFL02, str);
                gVar3.e(pointFL02);
            }
            uVar.A = true;
        }
    }

    @Override // mo0.a
    public void b() {
        if (d()) {
            u uVar = this.f366123c;
            jq0.g gVar = uVar.I;
            if (gVar != null) {
                gVar.f282055p = jq0.c.f282036e;
                ((jq0.l) gVar.f282088a).a();
            }
            jq0.g gVar2 = uVar.I;
            if (gVar2 != null) {
                gVar2.f282054o.d();
                gVar2.f282053n.d();
                gVar2.f282052m.d();
                ((jq0.l) gVar2.f282088a).a();
            }
        }
    }

    @Override // mo0.a
    public void c(float f16, float f17, boolean z16) {
        u uVar;
        ClipSegment clipSegmentE4;
        float fA;
        if (d() && (clipSegmentE4 = u.e4((uVar = this.f366123c))) != null) {
            float f18 = clipSegmentE4.o0().x;
            jq0.g gVar = uVar.I;
            if (gVar != null) {
                float f19 = clipSegmentE4.o0().x * f16;
                ((jq0.l) gVar.f282088a).a();
                fA = j0.a(f19, 1.0f, f16, 0.1f, gVar.f282054o, new jq0.d(gVar));
            } else {
                fA = 1.0f;
            }
            float f26 = f18 * fA;
            clipSegmentE4.t0(new PointF(f26, f26));
            uVar.G3().S3();
            jq0.g gVar2 = uVar.I;
            if (gVar2 != null) {
                PointF pointFO0 = clipSegmentE4.o0();
                kotlin.jvm.internal.o.f(pointFO0, "getLayerScale(...)");
                gVar2.f(pointFO0);
            }
            uVar.A = true;
        }
    }

    public final boolean d() {
        u uVar = this.f366123c;
        return uVar.G3().e4() && uVar.R3();
    }

    @Override // mo0.a
    public boolean onDown(float f16, float f17) {
        jq0.g gVar;
        boolean zD = d();
        if (zD && (gVar = this.f366123c.I) != null) {
            gVar.f282055p = jq0.c.f282035d;
            ((jq0.l) gVar.f282088a).a();
        }
        return zD;
    }
}

package pq0;

import android.graphics.PointF;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import java.util.Objects;

/* loaded from: classes6.dex */
public abstract class f extends r {

    /* renamed from: f */
    public final ElementSegment f329810f;

    /* renamed from: g */
    public MJTime f329811g;

    /* renamed from: h */
    public MJTime f329812h;

    /* renamed from: i */
    public boolean f329813i;

    /* renamed from: j */
    public lq0.a f329814j;

    /* renamed from: k */
    public lq0.d f329815k;

    /* renamed from: l */
    public MJTimeRange f329816l;

    /* renamed from: m */
    public lq0.c f329817m;

    /* renamed from: n */
    public float f329818n;

    /* renamed from: o */
    public boolean f329819o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ElementSegment elementSegment) {
        super(elementSegment);
        kotlin.jvm.internal.o.g(elementSegment, "elementSegment");
        this.f329810f = elementSegment;
        MJTime ZeroTime = MJTime.ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        this.f329811g = ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        this.f329812h = ZeroTime;
        this.f329814j = lq0.a.f299240d;
        this.f329815k = lq0.d.f299251d;
        MJTimeRange InvalidTimeRange = MJTimeRange.InvalidTimeRange;
        kotlin.jvm.internal.o.f(InvalidTimeRange, "InvalidTimeRange");
        this.f329816l = InvalidTimeRange;
        this.f329817m = lq0.c.f299247d;
        this.f329818n = 0.3f;
    }

    @Override // pq0.r
    public final void d() {
        int iOrdinal = this.f329849c.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 10) {
            ElementSegment elementSegment = this.f329810f;
            if (elementSegment.j0()) {
                bg.m mVarC = elementSegment.C();
                if (mVarC == bg.m.MovieClip || mVarC == bg.m.Music) {
                    elementSegment.s0(elementSegment.w().add(elementSegment.i0()));
                } else if (mVarC == bg.m.ImageClip) {
                    elementSegment.s0(elementSegment.f29965d);
                }
            }
        }
    }

    @Override // pq0.r
    public final void e() {
        int iOrdinal = this.f329849c.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 10) {
            ElementSegment elementSegment = this.f329810f;
            if (elementSegment.k0()) {
                bg.m mVarC = elementSegment.C();
                if (mVarC != bg.m.MovieClip && mVarC != bg.m.Music) {
                    if (mVarC == bg.m.ImageClip) {
                        elementSegment.r0(elementSegment.f29965d);
                    }
                } else {
                    MJTime mJTimeW = elementSegment.w();
                    MJTime mJTimeX = MJTime.ZeroTime;
                    Timeline timelineD = elementSegment.D();
                    if (timelineD != null) {
                        mJTimeX = ElementSegment.X(elementSegment, timelineD);
                    }
                    elementSegment.r0(mJTimeW.add(mJTimeX));
                }
            }
        }
    }

    public final boolean o(PointF pointF) {
        kotlin.jvm.internal.o.g(pointF, "pointF");
        ElementSegment elementSegment = this.f329810f;
        if (!elementSegment.q0()) {
            return false;
        }
        Timeline timelineD = elementSegment.D();
        if (timelineD == null) {
            return true;
        }
        ElementSegment.Z(elementSegment, pointF, timelineD);
        return true;
    }

    public final boolean p(float f16) {
        ElementSegment elementSegment = this.f329810f;
        if (!elementSegment.q0()) {
            return false;
        }
        Timeline timelineD = elementSegment.D();
        if (timelineD == null) {
            return true;
        }
        ElementSegment.J(elementSegment, f16, timelineD);
        return true;
    }

    public final void q(PointF layerScale) {
        kotlin.jvm.internal.o.g(layerScale, "layerScale");
        ElementSegment elementSegment = this.f329810f;
        if (elementSegment.q0()) {
            elementSegment.t0(layerScale);
        }
    }

    public final boolean r(float f16, boolean z16, boolean z17) {
        int iOrdinal = this.f329814j.ordinal();
        ElementSegment elementSegment = this.f329810f;
        if (iOrdinal == 1) {
            return (f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1)) < 0 ? elementSegment.j0() && !z16 : elementSegment.z().sub(elementSegment.f29964c).bigThan(MJTime.ZeroTime);
        }
        if (iOrdinal != 2) {
            return false;
        }
        return (f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1)) > 0 ? elementSegment.k0() && !z17 : elementSegment.z().sub(elementSegment.f29964c).bigThan(MJTime.ZeroTime);
    }

    public PointF s() {
        return new PointF(0.5f, 0.5f);
    }

    public PointF t() {
        return new PointF(0.5f, 0.5f);
    }

    public MJTime u(MJTime duration) {
        kotlin.jvm.internal.o.g(duration, "duration");
        MJTime mJTimeMax = MJTime.max(MJTime.ZeroTime, duration);
        kotlin.jvm.internal.o.f(mJTimeMax, "max(...)");
        return mJTimeMax;
    }

    public final boolean v(MJTime duration) {
        kotlin.jvm.internal.o.g(duration, "duration");
        if (duration.equalsTo(f())) {
            return false;
        }
        MJTime mJTimeF = f();
        this.f329810f.r0(duration);
        MJTime mJTimeF2 = f();
        duration.toSeconds();
        mJTimeF.toSeconds();
        mJTimeF2.toSeconds();
        i().getEndTime().toSeconds();
        return !mJTimeF.equalsTo(mJTimeF2);
    }

    public final boolean w(MJTime duration) {
        kotlin.jvm.internal.o.g(duration, "duration");
        if (duration.equalsTo(f())) {
            return false;
        }
        MJTime mJTimeF = f();
        this.f329810f.s0(duration);
        MJTime mJTimeF2 = f();
        Objects.toString(this.f329849c);
        duration.toSeconds();
        mJTimeF.toSeconds();
        mJTimeF2.toSeconds();
        h().toSeconds();
        return !mJTimeF.equalsTo(mJTimeF2);
    }
}

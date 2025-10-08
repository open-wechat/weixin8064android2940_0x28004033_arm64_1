package pq0;

import android.graphics.PointF;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import rq0.z6;

/* loaded from: classes6.dex */
public final class o extends c {

    /* renamed from: q */
    public final MusicSegment f329834q;

    /* renamed from: r */
    public z6 f329835r;

    /* renamed from: s */
    public float[] f329836s;

    /* renamed from: t */
    public MJTimeRange f329837t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(MusicSegment musicSegment) {
        super(musicSegment);
        kotlin.jvm.internal.o.g(musicSegment, "musicSegment");
        this.f329834q = musicSegment;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof pq0.n
            if (r0 == 0) goto L13
            r0 = r11
            pq0.n r0 = (pq0.n) r0
            int r1 = r0.f329833h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f329833h = r1
            goto L18
        L13:
            pq0.n r0 = new pq0.n
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f329831f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f329833h
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r1 = r0.f329830e
            com.tencent.maas.model.time.MJTimeRange r1 = (com.tencent.maas.model.time.MJTimeRange) r1
            java.lang.Object r0 = r0.f329829d
            pq0.o r0 = (pq0.o) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L65
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L38:
            kotlin.ResultKt.throwOnFailure(r11)
            com.tencent.maas.model.time.MJTimeRange r11 = r10.E()
            rq0.z6 r2 = r10.f329835r
            if (r2 == 0) goto L6c
            com.tencent.maas.model.time.MJTime r5 = r11.getDuration()
            java.lang.String r6 = "getDuration(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            r0.f329829d = r10
            r0.f329830e = r11
            r0.f329833h = r4
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            rq0.y6 r7 = new rq0.y6
            com.tencent.maas.moviecomposing.segments.MusicSegment r8 = r10.f329834q
            r7.<init>(r2, r8, r5, r3)
            java.lang.Object r0 = kotlinx.coroutines.l.g(r6, r7, r0)
            if (r0 != r1) goto L62
            return r1
        L62:
            r1 = r11
            r11 = r0
            r0 = r10
        L65:
            float[] r11 = (float[]) r11
            r9 = r0
            r0 = r11
            r11 = r1
            r1 = r9
            goto L6e
        L6c:
            r1 = r10
            r0 = r3
        L6e:
            r1.f329837t = r11
            if (r0 == 0) goto L7a
            r11 = 1060554932(0x3f36c8b4, float:0.714)
            r2 = 0
            float[] r3 = mr0.t.a(r0, r2, r11, r4, r3)
        L7a:
            r1.f329836s = r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.o.D(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final MJTimeRange E() {
        MusicSegment musicSegment = this.f329834q;
        return new MJTimeRange(MJTime.ZeroTime, musicSegment.i0().add(musicSegment.z()).add(MJTime.fromSeconds(120.0d)));
    }

    public final boolean F(String styleID) {
        kotlin.jvm.internal.o.g(styleID, "styleID");
        MusicSegment musicSegment = this.f329834q;
        musicSegment.getClass();
        Timeline timelineD = musicSegment.D();
        String strH1 = timelineD != null ? MusicSegment.H1(musicSegment, timelineD) : "";
        musicSegment.getClass();
        Timeline timelineD2 = musicSegment.D();
        String strA1 = timelineD2 != null ? MusicSegment.A1(musicSegment, timelineD2) : "";
        musicSegment.getClass();
        Boolean boolB1 = Boolean.FALSE;
        Timeline timelineD3 = musicSegment.D();
        boolean zBooleanValue = (timelineD3 != null ? MusicSegment.J1(musicSegment, styleID, timelineD3) : boolB1).booleanValue();
        musicSegment.getClass();
        Timeline timelineD4 = musicSegment.D();
        boolean zBooleanValue2 = (timelineD4 != null ? MusicSegment.L1(musicSegment, strA1, timelineD4) : boolB1).booleanValue();
        musicSegment.getClass();
        Timeline timelineD5 = musicSegment.D();
        if (timelineD5 != null) {
            boolB1 = MusicSegment.B1(musicSegment, strH1, timelineD5);
        }
        return zBooleanValue && zBooleanValue2 && boolB1.booleanValue();
    }

    @Override // pq0.f
    public PointF s() {
        return new PointF(0.5f, 0.88f);
    }

    @Override // pq0.f
    public PointF t() {
        return new PointF(0.5f, 0.82f);
    }

    @Override // pq0.f
    public MJTime u(MJTime duration) {
        kotlin.jvm.internal.o.g(duration, "duration");
        MJTime mJTimeP0 = this.f329834q.p0();
        kotlin.jvm.internal.o.f(mJTimeP0, "getTotalDurationIncludingExpandable(...)");
        if (duration.bigThan(mJTimeP0)) {
            duration = mJTimeP0;
        }
        return super.u(duration);
    }
}

package pq0;

import android.graphics.PointF;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.CaptionItem;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import java.util.List;
import np0.b3;

/* loaded from: classes6.dex */
public final class q extends c implements i {

    /* renamed from: q, reason: collision with root package name */
    public final NarrationSegment f329842q;

    /* renamed from: r, reason: collision with root package name */
    public final b3 f329843r;

    /* renamed from: s, reason: collision with root package name */
    public float[] f329844s;

    /* renamed from: t, reason: collision with root package name */
    public ho0.u f329845t;

    /* renamed from: u, reason: collision with root package name */
    public ho0.w f329846u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(NarrationSegment narrationSegment) {
        super(narrationSegment);
        kotlin.jvm.internal.o.g(narrationSegment, "narrationSegment");
        this.f329842q = narrationSegment;
        this.f329843r = new b3();
        this.f329844s = new float[0];
        this.f329845t = ho0.u.f263601e;
        this.f329846u = ho0.w.f263609f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof pq0.p
            if (r0 == 0) goto L13
            r0 = r8
            pq0.p r0 = (pq0.p) r0
            int r1 = r0.f329841g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f329841g = r1
            goto L18
        L13:
            pq0.p r0 = new pq0.p
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f329839e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f329841g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f329838d
            pq0.q r0 = (pq0.q) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            com.tencent.maas.moviecomposing.segments.NarrationSegment r8 = r7.f329842q
            com.tencent.maas.model.time.MJTime r2 = r8.p0()
            java.lang.String r4 = "getTotalDurationIncludingExpandable(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            r0.f329838d = r7
            r0.f329841g = r3
            np0.b3 r3 = r7.f329843r
            r3.getClass()
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293216c
            np0.a3 r5 = new np0.a3
            r6 = 0
            r5.<init>(r2, r3, r8, r6)
            java.lang.Object r8 = kotlinx.coroutines.l.g(r4, r5, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            r0 = r7
        L5a:
            float[] r8 = (float[]) r8
            r0.f329844s = r8
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.q.D(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String E() {
        NarrationSegment narrationSegment = this.f329842q;
        narrationSegment.getClass();
        Timeline timelineD = narrationSegment.D();
        return timelineD != null ? NarrationSegment.E1(narrationSegment, timelineD) : "";
    }

    public final List F() {
        CaptionItem[] captionItemArrP1 = this.f329842q.P1();
        kotlin.jvm.internal.o.f(captionItemArrP1, "getCaptionItems(...)");
        return ph5.z.u0(captionItemArrP1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean G(pq0.a0 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "timelineViewModel"
            kotlin.jvm.internal.o.g(r6, r0)
            pq0.v r6 = r6.f329777g
            java.util.List r6 = r6.f329859g
            boolean r0 = r6 instanceof java.util.Collection
            r1 = 0
            if (r0 == 0) goto L17
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L17
            goto Lab
        L17:
            java.util.Iterator r6 = r6.iterator()
        L1b:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r6.next()
            pq0.q r0 = (pq0.q) r0
            com.tencent.maas.base.MJID r2 = r0.f329848b
            com.tencent.maas.base.MJID r3 = r5.f329848b
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            r3 = 1
            if (r2 == 0) goto L35
        L32:
            r0 = r1
            goto La8
        L35:
            lq0.a r2 = r5.f329814j
            int r2 = r2.ordinal()
            if (r2 == 0) goto L7b
            if (r2 == r3) goto L6e
            r4 = 2
            if (r2 != r4) goto L68
            com.tencent.maas.model.time.MJTimeRange r2 = r0.i()
            com.tencent.maas.model.time.MJTimeRange r4 = r5.i()
            com.tencent.maas.model.time.MJTime r4 = r4.getEndTime()
            boolean r2 = r2.containsTime(r4)
            if (r2 == 0) goto L32
            com.tencent.maas.model.time.MJTime r0 = r0.h()
            com.tencent.maas.model.time.MJTimeRange r2 = r5.i()
            com.tencent.maas.model.time.MJTime r2 = r2.getEndTime()
            boolean r0 = r0.equalsTo(r2)
            if (r0 == 0) goto L32
        L66:
            r0 = r3
            goto La8
        L68:
            oh5.j r6 = new oh5.j
            r6.<init>()
            throw r6
        L6e:
            com.tencent.maas.model.time.MJTimeRange r0 = r0.i()
            com.tencent.maas.model.time.MJTime r2 = r5.h()
            boolean r0 = r0.containsTime(r2)
            goto La8
        L7b:
            com.tencent.maas.model.time.MJTimeRange r2 = r0.i()
            com.tencent.maas.model.time.MJTime r2 = r2.getStartTime()
            com.tencent.maas.model.time.MJTimeRange r4 = r5.i()
            com.tencent.maas.model.time.MJTime r4 = r4.getEndTime()
            boolean r2 = r2.smallThan(r4)
            if (r2 == 0) goto L32
            com.tencent.maas.model.time.MJTimeRange r0 = r0.i()
            com.tencent.maas.model.time.MJTime r0 = r0.getEndTime()
            com.tencent.maas.model.time.MJTimeRange r2 = r5.i()
            com.tencent.maas.model.time.MJTime r2 = r2.getStartTime()
            boolean r0 = r0.bigThan(r2)
            if (r0 == 0) goto L32
            goto L66
        La8:
            if (r0 == 0) goto L1b
            r1 = r3
        Lab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.q.G(pq0.a0):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean H(android.graphics.Rect r8, pq0.a0 r9, mq0.h r10) {
        /*
            r7 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            pq0.v r9 = r9.f329777g
            java.util.List r9 = r9.f329859g
            boolean r1 = r9 instanceof java.util.Collection
            r2 = 0
            if (r1 == 0) goto L16
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto L16
            goto L92
        L16:
            java.util.Iterator r9 = r9.iterator()
        L1a:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L92
            java.lang.Object r1 = r9.next()
            pq0.q r1 = (pq0.q) r1
            com.tencent.maas.base.MJID r3 = r1.f329848b
            com.tencent.maas.base.MJID r4 = r7.f329848b
            boolean r3 = kotlin.jvm.internal.o.b(r3, r4)
            r4 = 1
            if (r3 == 0) goto L33
        L31:
            r1 = r2
            goto L8f
        L33:
            com.tencent.maas.base.MJID r1 = r1.f329848b
            android.graphics.Rect r1 = r10.b(r1, r2)
            r0.set(r1)
            lq0.a r1 = r7.f329814j
            int r1 = r1.ordinal()
            if (r1 == 0) goto L76
            if (r1 == r4) goto L62
            r3 = 2
            if (r1 != r3) goto L5c
            int r1 = r0.left
            int r3 = r8.right
            if (r1 > r3) goto L53
            int r5 = r0.right
            if (r5 >= r3) goto L74
        L53:
            int r5 = r8.left
            if (r1 < r5) goto L31
            int r1 = r0.right
            if (r1 > r3) goto L31
            goto L74
        L5c:
            oh5.j r8 = new oh5.j
            r8.<init>()
            throw r8
        L62:
            int r1 = r0.left
            int r3 = r8.left
            if (r1 > r3) goto L6c
            int r5 = r0.right
            if (r5 >= r3) goto L74
        L6c:
            if (r1 < r3) goto L31
            int r1 = r0.right
            int r3 = r8.right
            if (r1 > r3) goto L31
        L74:
            r1 = r4
            goto L8f
        L76:
            int r1 = r0.left
            int r3 = r8.left
            if (r1 > r3) goto L80
            int r5 = r0.right
            if (r5 >= r3) goto L74
        L80:
            int r5 = r8.right
            if (r1 > r5) goto L88
            int r6 = r0.right
            if (r6 >= r5) goto L74
        L88:
            if (r1 < r3) goto L31
            int r1 = r0.right
            if (r1 > r5) goto L31
            goto L74
        L8f:
            if (r1 == 0) goto L1a
            r2 = r4
        L92:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.q.H(android.graphics.Rect, pq0.a0, mq0.h):boolean");
    }

    public final boolean I(String colorStyleID) {
        kotlin.jvm.internal.o.g(colorStyleID, "colorStyleID");
        NarrationSegment narrationSegment = this.f329842q;
        narrationSegment.getClass();
        Boolean boolJ1 = Boolean.FALSE;
        Timeline timelineD = narrationSegment.D();
        if (timelineD != null) {
            boolJ1 = NarrationSegment.J1(narrationSegment, colorStyleID, timelineD);
        }
        return boolJ1.booleanValue();
    }

    public final boolean J(String fontName) {
        kotlin.jvm.internal.o.g(fontName, "fontName");
        NarrationSegment narrationSegment = this.f329842q;
        narrationSegment.getClass();
        Boolean boolF1 = Boolean.FALSE;
        Timeline timelineD = narrationSegment.D();
        if (timelineD != null) {
            boolF1 = NarrationSegment.F1(narrationSegment, fontName, timelineD);
        }
        return boolF1.booleanValue();
    }

    public final void K(List captionItems) {
        kotlin.jvm.internal.o.g(captionItems, "captionItems");
        NarrationSegment narrationSegment = this.f329842q;
        narrationSegment.getClass();
        Boolean boolH1 = Boolean.FALSE;
        Timeline timelineD = narrationSegment.D();
        if (timelineD != null) {
            boolH1 = NarrationSegment.H1(narrationSegment, captionItems, timelineD);
        }
        boolH1.booleanValue();
    }

    public final boolean L(String captionStyleID) {
        kotlin.jvm.internal.o.g(captionStyleID, "captionStyleID");
        NarrationSegment narrationSegment = this.f329842q;
        narrationSegment.getClass();
        Timeline timelineD = narrationSegment.D();
        String strG1 = timelineD != null ? NarrationSegment.G1(narrationSegment, timelineD) : "";
        Timeline timelineD2 = narrationSegment.D();
        String strK1 = timelineD2 != null ? NarrationSegment.K1(narrationSegment, timelineD2) : "";
        Boolean boolD1 = Boolean.FALSE;
        Timeline timelineD3 = narrationSegment.D();
        if (timelineD3 != null) {
            boolD1 = NarrationSegment.D1(narrationSegment, captionStyleID, timelineD3);
        }
        return boolD1.booleanValue() && I(strG1) && J(strK1);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M(ho0.w r5) {
        /*
            r4 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.o.g(r5, r0)
            ho0.v r1 = ho0.w.f263607d
            ho0.w r2 = r4.f329846u
            r1.getClass()
            kotlin.jvm.internal.o.g(r2, r0)
            int r0 = r2.ordinal()
            r1 = 1
            if (r0 == 0) goto L30
            if (r0 == r1) goto L2b
            r3 = 2
            if (r0 != r3) goto L25
            ho0.w r0 = ho0.w.f263608e
            if (r5 == r0) goto L3a
            ho0.w r0 = ho0.w.f263609f
            if (r5 != r0) goto L39
            goto L3a
        L25:
            oh5.j r5 = new oh5.j
            r5.<init>()
            throw r5
        L2b:
            ho0.w r0 = ho0.w.f263608e
            if (r5 != r0) goto L39
            goto L3a
        L30:
            ho0.w r0 = ho0.w.f263610g
            if (r5 == r0) goto L3a
            ho0.w r0 = ho0.w.f263609f
            if (r5 != r0) goto L39
            goto L3a
        L39:
            r1 = 0
        L3a:
            if (r1 == 0) goto L3d
            goto L3e
        L3d:
            r5 = r2
        L3e:
            r4.f329846u = r5
            r4.toString()
            ho0.w r5 = r4.f329846u
            java.util.Objects.toString(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pq0.q.M(ho0.w):void");
    }

    @Override // pq0.i
    public ho0.u b() {
        return this.f329845t;
    }

    @Override // pq0.i
    public void c(ho0.u uVar) {
        kotlin.jvm.internal.o.g(uVar, "<set-?>");
        this.f329845t = uVar;
    }

    @Override // pq0.f
    public PointF s() {
        return new PointF(0.5f, 0.69f);
    }

    @Override // pq0.f
    public PointF t() {
        return new PointF(0.5f, 0.7f);
    }
}

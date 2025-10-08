package cp0;

/* loaded from: classes12.dex */
public final class z5 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q6 f205135d;

    public z5(q6 q6Var) {
        this.f205135d = q6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006b  */
    @Override // androidx.lifecycle.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onChanged(java.lang.Object r11) {
        /*
            r10 = this;
            com.tencent.maas.model.time.MJTime r11 = (com.tencent.maas.model.time.MJTime) r11
            cp0.q6 r0 = r10.f205135d
            rq0.y8 r1 = r0.G3()
            androidx.lifecycle.g0 r1 = r1.A
            java.lang.Object r1 = r1.getValue()
            rq0.b7 r2 = rq0.b7.f347809h
            if (r1 == r2) goto L14
            goto L8d
        L14:
            kotlin.jvm.internal.o.d(r11)
            pq0.a0 r1 = r0.o4()
            if (r1 != 0) goto L1f
            goto L8d
        L1f:
            pq0.r r2 = r1.n()
            boolean r3 = r2 instanceof pq0.c
            r4 = 0
            if (r3 == 0) goto L2b
            pq0.c r2 = (pq0.c) r2
            goto L2c
        L2b:
            r2 = r4
        L2c:
            if (r2 != 0) goto L2f
            goto L8d
        L2f:
            com.tencent.maas.model.time.MJTimeRange r3 = r2.y()
            com.tencent.maas.model.time.MJTime r3 = r3.getStartTime()
            if (r3 != 0) goto L3a
            goto L8d
        L3a:
            com.tencent.maas.moviecomposing.segments.Segment r2 = r2.f329847a
            boolean r5 = r2 instanceof com.tencent.maas.moviecomposing.segments.ClipSegment
            if (r5 == 0) goto L43
            com.tencent.maas.moviecomposing.segments.ClipSegment r2 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r2
            goto L44
        L43:
            r2 = r4
        L44:
            if (r2 == 0) goto L6b
            double r5 = r2.v1()
            java.lang.Double r2 = java.lang.Double.valueOf(r5)
            double r5 = r2.doubleValue()
            boolean r7 = java.lang.Double.isInfinite(r5)
            if (r7 != 0) goto L60
            boolean r5 = java.lang.Double.isNaN(r5)
            if (r5 != 0) goto L60
            r5 = 1
            goto L61
        L60:
            r5 = 0
        L61:
            if (r5 == 0) goto L64
            r4 = r2
        L64:
            if (r4 == 0) goto L6b
            double r4 = r4.doubleValue()
            goto L6d
        L6b:
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L6d:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineSegmentTimelineView r2 = r0.n4()
            mq0.i r2 = r2.getTimelineLayoutType()
            float r1 = r1.s(r2)
            double r1 = (double) r1
            double r6 = r11.toSeconds()
            double r8 = r3.toSeconds()
            double r6 = r6 - r8
            double r1 = r1 * r6
            double r1 = r1 * r4
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineCursor r11 = r0.i4()
            float r0 = (float) r1
            r11.setCursorOffset(r0)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.z5.onChanged(java.lang.Object):void");
    }
}

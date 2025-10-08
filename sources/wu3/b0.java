package wu3;

/* loaded from: classes4.dex */
public final class b0 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f417354a;

    public b0(k0 k0Var) {
        this.f417354a = k0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009d A[PHI: r6
  0x009d: PHI (r6v8 float) = (r6v4 float), (r6v5 float) binds: [B:32:0x009b, B:35:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(float r10) {
        /*
            r9 = this;
            java.lang.String r0 = "onOverScroll"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$mOnOverScrollActionListener$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            wu3.k0 r2 = r9.f417354a
            wu3.k0.c(r2)
            java.lang.String r3 = "access$getMIsOverMinDistance$p"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView r5 = wu3.k0.d(r2)
            r6 = 0
            if (r5 == 0) goto L23
            androidx.recyclerview.widget.c2 r5 = r5.getAdapter()
            goto L24
        L23:
            r5 = r6
        L24:
            boolean r7 = r5 instanceof wu3.g
            if (r7 == 0) goto L2b
            r6 = r5
            wu3.g r6 = (wu3.g) r6
        L2b:
            int r5 = wu3.k0.c(r2)
            float r5 = (float) r5
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            java.lang.String r7 = "access$setMIsOverMinDistance$p"
            r8 = 1
            if (r5 < 0) goto L58
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            boolean r5 = r2.f417444x
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            if (r5 != 0) goto L70
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r4)
            r2.f417444x = r8
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r4)
            if (r6 == 0) goto L4e
            r6.x(r8)
        L4e:
            r3 = 2
            long[] r3 = new long[r3]
            r3 = {x00d6: FILL_ARRAY_DATA , data: [0, 80} // fill-array
            pw3.x0.H0(r3)
            goto L70
        L58:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            boolean r5 = r2.f417444x
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            if (r5 == 0) goto L70
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r4)
            r3 = 0
            r2.f417444x = r3
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r4)
            if (r6 == 0) goto L70
            r6.x(r3)
        L70:
            java.lang.String r3 = "access$getMAdLookbookPagAnimLogic$p"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            wu3.s0 r2 = r2.f417435o
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            if (r2 == 0) goto Ld2
            java.lang.String r3 = "onOverSlideScroll"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            com.tencent.mm.view.MMPAGView r5 = r2.f417483g
            if (r5 == 0) goto Lcf
            int r6 = r2.f417484h
            if (r6 == 0) goto Lcb
            int r2 = r2.f417485i
            if (r2 != 0) goto L91
            goto Lcb
        L91:
            float r2 = (float) r6
            r6 = 1045220556(0x3e4ccccc, float:0.19999999)
            float r2 = r2 * r6
            float r10 = r10 / r2
            r6 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r7 <= 0) goto L9f
        L9d:
            r10 = r6
            goto La5
        L9f:
            r6 = 0
            int r7 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r7 >= 0) goto La5
            goto L9d
        La5:
            float r6 = (float) r8
            float r7 = r6 - r10
            float r2 = r2 * r7
            r5.setTranslationX(r2)
            r2 = 1045220557(0x3e4ccccd, float:0.2)
            float r10 = r10 * r2
            float r6 = r6 + r10
            int r10 = r5.getWidth()
            float r10 = (float) r10
            r5.setPivotX(r10)
            int r10 = r5.getHeight()
            float r10 = (float) r10
            r2 = 1073741824(0x40000000, float:2.0)
            float r10 = r10 / r2
            r5.setPivotY(r10)
            r5.setScaleX(r6)
            r5.setScaleY(r6)
            goto Lcf
        Lcb:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            goto Ld2
        Lcf:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
        Ld2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.b0.a(float):void");
    }
}

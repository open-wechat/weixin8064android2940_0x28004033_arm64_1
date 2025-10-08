package jz3;

import android.content.Context;
import android.graphics.Rect;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.coroutines.Continuation;
import wq4.q84;

/* loaded from: classes4.dex */
public final class z3 extends v0 implements n04.d {

    /* renamed from: q1, reason: collision with root package name */
    public FlexibleVideoView f285207q1;

    /* renamed from: r1, reason: collision with root package name */
    public final int[] f285208r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f285208r1 = new int[]{0, 0};
    }

    @Override // jz3.c2
    public boolean B() {
        SnsMethodCalculate.markStartTimeMs("enableRepeatLoad", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        SnsMethodCalculate.markEndTimeMs("enableRepeatLoad", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // jz3.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object D(kotlin.coroutines.Continuation r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.z3.D(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.c2
    public Object E(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        return bool;
    }

    @Override // jz3.v0
    public View Q(int i16) {
        SnsMethodCalculate.markStartTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        FlexibleVideoView flexibleVideoView = this.f285207q1;
        if (flexibleVideoView != null) {
            SnsMethodCalculate.markEndTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
            return flexibleVideoView;
        }
        kotlin.jvm.internal.o.o("videoView");
        throw null;
    }

    public final void T(ViewGroup.LayoutParams layoutParams) {
        nz3.p pVarK;
        TimeLineObject timeLineObjectM1;
        SnsMethodCalculate.markStartTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null || (timeLineObjectM1 = pVarK.m1()) == null) {
            SnsMethodCalculate.markEndTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
            return;
        }
        Pair pairK = tv0.y.k(timeLineObjectM1, getContext(), false);
        Object first = pairK.first;
        kotlin.jvm.internal.o.f(first, "first");
        layoutParams.width = ((Number) first).intValue();
        Object second = pairK.second;
        kotlin.jvm.internal.o.f(second, "second");
        layoutParams.height = ((Number) second).intValue();
        x("MicroMsg.Improve.VideoFlexibleTimelineItem", "[" + getMediaId() + "]width:" + pairK.first + " height:" + pairK.second);
        SnsMethodCalculate.markEndTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // jz3.v0, kz3.f1, jz3.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(c75.s0 r20, pz3.a r21, int r22, boolean r23, kotlin.coroutines.Continuation r24) {
        /*
            r19 = this;
            r6 = r19
            r0 = r24
            java.lang.String r7 = "onBindViewHolder"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            boolean r1 = r0 instanceof jz3.x3
            if (r1 == 0) goto L1f
            r1 = r0
            jz3.x3 r1 = (jz3.x3) r1
            int r2 = r1.f285189h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1f
            int r2 = r2 - r3
            r1.f285189h = r2
            goto L24
        L1f:
            jz3.x3 r1 = new jz3.x3
            r1.<init>(r6, r0)
        L24:
            r5 = r1
            java.lang.Object r0 = r5.f285187f
            uh5.a r9 = uh5.a.f373049d
            int r1 = r5.f285189h
            java.lang.String r10 = "videoView"
            r2 = 1
            r11 = 0
            if (r1 == 0) goto L4d
            if (r1 != r2) goto L42
            java.lang.Object r1 = r5.f285186e
            pz3.a r1 = (pz3.a) r1
            java.lang.Object r2 = r5.f285185d
            jz3.z3 r2 = (jz3.z3) r2
            kotlin.ResultKt.throwOnFailure(r0)
            r12 = r1
            goto Lb3
        L42:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            throw r0
        L4d:
            kotlin.ResultKt.throwOnFailure(r0)
            java.util.ArrayList r0 = kz3.f1.J(r19)
            java.util.Iterator r0 = r0.iterator()
        L58:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L69
            java.lang.Object r1 = r0.next()
            kz3.g r1 = (kz3.g) r1
            boolean r3 = r1 instanceof kz3.h1
            if (r3 == 0) goto L58
            goto L6a
        L69:
            r1 = r11
        L6a:
            if (r1 != 0) goto L96
            java.util.ArrayList r0 = r19.getClickInstanceList()
            kz3.h1 r1 = new kz3.h1
            android.content.Context r3 = r19.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            r1.<init>(r3)
            com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView r13 = r6.f285207q1
            if (r13 == 0) goto L92
            r14 = 0
            r15 = 1
            r16 = 0
            r17 = 10
            r18 = 0
            r12 = r1
            kz3.g.l(r12, r13, r14, r15, r16, r17, r18)
            r0.add(r1)
            goto L96
        L92:
            kotlin.jvm.internal.o.o(r10)
            throw r11
        L96:
            r5.f285185d = r6
            r12 = r21
            r5.f285186e = r12
            r5.f285189h = r2
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            java.lang.Object r0 = super.c(r1, r2, r3, r4, r5)
            if (r0 != r9) goto Lb2
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            return r9
        Lb2:
            r2 = r6
        Lb3:
            com.tencent.mm.plugin.sns.ui.kg r0 = com.tencent.mm.plugin.sns.ui.lg.f159735c
            com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView r1 = r2.f285207q1
            if (r1 == 0) goto Lc6
            nz3.p r2 = r12.k()
            r0.e(r1, r2)
            oh5.f0 r0 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            return r0
        Lc6:
            kotlin.jvm.internal.o.o(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.z3.c(c75.s0, pz3.a, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null) {
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
            return;
        }
        q84 q84VarW0 = pVarK.W0();
        if (q84VarW0 == null) {
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
            return;
        }
        if (q84VarW0.f408100e == 8) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.VideoFlexibleTimelineItem", "[" + getMediaId() + "]background video no auto play", null);
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
            return;
        }
        FlexibleVideoView flexibleVideoView = this.f285207q1;
        if (flexibleVideoView == null) {
            kotlin.jvm.internal.o.o("videoView");
            throw null;
        }
        FlexibleVideoView.m(flexibleVideoView, false, false, false, 7, null);
        n04.g.a().e(this);
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        FlexibleVideoView flexibleVideoView = this.f285207q1;
        if (flexibleVideoView == null) {
            kotlin.jvm.internal.o.o("videoView");
            throw null;
        }
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        boolean z16 = flexibleVideoView.f159322r;
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        flexibleVideoView.k(!z16);
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        int[] iArr = new int[2];
        FlexibleVideoView flexibleVideoView = this.f285207q1;
        if (flexibleVideoView == null) {
            kotlin.jvm.internal.o.o("videoView");
            throw null;
        }
        flexibleVideoView.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        FlexibleVideoView flexibleVideoView2 = this.f285207q1;
        if (flexibleVideoView2 == null) {
            kotlin.jvm.internal.o.o("videoView");
            throw null;
        }
        int measuredWidth = flexibleVideoView2.getMeasuredWidth();
        FlexibleVideoView flexibleVideoView3 = this.f285207q1;
        if (flexibleVideoView3 == null) {
            kotlin.jvm.internal.o.o("videoView");
            throw null;
        }
        Rect rect = new Rect(i16, i17, measuredWidth + i16, flexibleVideoView3.getMeasuredHeight() + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        return rect;
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        return 38;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // jz3.v0, jz3.g2, jz3.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            java.lang.String r0 = "onViewRecycled"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r12 instanceof jz3.y3
            if (r2 == 0) goto L1b
            r2 = r12
            jz3.y3 r2 = (jz3.y3) r2
            int r3 = r2.f285199g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f285199g = r3
            goto L20
        L1b:
            jz3.y3 r2 = new jz3.y3
            r2.<init>(r11, r12)
        L20:
            java.lang.Object r12 = r2.f285197e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f285199g
            r5 = 1
            if (r4 == 0) goto L3e
            if (r4 != r5) goto L33
            java.lang.Object r2 = r2.f285196d
            jz3.z3 r2 = (jz3.z3) r2
            kotlin.ResultKt.throwOnFailure(r12)
            goto L50
        L33:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r12
        L3e:
            kotlin.ResultKt.throwOnFailure(r12)
            r2.f285196d = r11
            r2.f285199g = r5
            java.lang.Object r12 = super.h(r2)
            if (r12 != r3) goto L4f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L4f:
            r2 = r11
        L50:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r3 = "onViewRecycled id:"
            r12.<init>(r3)
            pz3.a r3 = r2.getData()
            r4 = 0
            if (r3 == 0) goto L6a
            nz3.p r3 = r3.k()
            if (r3 == 0) goto L6a
            java.lang.String r3 = r3.f1()
            goto L6b
        L6a:
            r3 = r4
        L6b:
            r12.append(r3)
            java.lang.String r12 = r12.toString()
            java.lang.String r3 = "MicroMsg.Improve.VideoFlexibleTimelineItem"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r12, r4)
            com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView r5 = r2.f285207q1
            if (r5 == 0) goto La2
            r6 = 1
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView.r(r5, r6, r7, r8, r9, r10)
            n04.g r12 = n04.g.a()
            r12.getClass()
            java.lang.String r3 = "viewRecycled"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ui.video.SightPlayViewManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            java.util.Set r12 = r12.f308003a
            java.util.HashSet r12 = (java.util.HashSet) r12
            r12.remove(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            oh5.f0 r12 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r12
        La2:
            java.lang.String r12 = "videoView"
            kotlin.jvm.internal.o.o(r12)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.z3.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        this.f285207q1 = new FlexibleVideoView(getContext());
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
        T(layoutParams);
        FlexibleVideoView flexibleVideoView = this.f285207q1;
        if (flexibleVideoView == null) {
            kotlin.jvm.internal.o.o("videoView");
            throw null;
        }
        oh5.l lVar = new oh5.l(flexibleVideoView, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        return "VideoFlexibleTimelineItem";
    }

    @Override // jz3.g2
    public void o() {
        SnsMethodCalculate.markStartTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        super.o();
        FlexibleVideoView flexibleVideoView = this.f285207q1;
        if (flexibleVideoView == null) {
            kotlin.jvm.internal.o.o("videoView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = flexibleVideoView.getLayoutParams();
        kotlin.jvm.internal.o.d(layoutParams);
        T(layoutParams);
        FlexibleVideoView flexibleVideoView2 = this.f285207q1;
        if (flexibleVideoView2 == null) {
            kotlin.jvm.internal.o.o("videoView");
            throw null;
        }
        flexibleVideoView2.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            int rawX = (int) motionEvent.getRawX();
            int[] iArr = this.f285208r1;
            iArr[0] = rawX;
            iArr[1] = (int) motionEvent.getRawY();
            FlexibleVideoView flexibleVideoView = this.f285207q1;
            if (flexibleVideoView == null) {
                kotlin.jvm.internal.o.o("videoView");
                throw null;
            }
            flexibleVideoView.setTag(R.id.ohu, iArr);
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        return zOnInterceptTouchEvent;
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        FlexibleVideoView flexibleVideoView = this.f285207q1;
        if (flexibleVideoView == null) {
            kotlin.jvm.internal.o.o("videoView");
            throw null;
        }
        flexibleVideoView.k(true);
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
    }

    @Override // n04.d
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.improve.item.VideoFlexibleTimelineItem");
    }
}

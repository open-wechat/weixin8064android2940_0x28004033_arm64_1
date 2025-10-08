package jz3;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.memory.ui.QPictureView;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.MaskImageWithLivePhotoTagView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.q84;
import wq4.r50;
import wq4.s84;

/* loaded from: classes4.dex */
public final class o3 extends v0 {

    /* renamed from: q1, reason: collision with root package name */
    public final ColorDrawable f285075q1;

    /* renamed from: r1, reason: collision with root package name */
    public MaskImageView f285076r1;

    /* renamed from: s1, reason: collision with root package name */
    public MaskImageWithLivePhotoTagView f285077s1;

    /* renamed from: t1, reason: collision with root package name */
    public View f285078t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f285075q1 = new ColorDrawable(is4.a.d(context, R.color.f35333d));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // jz3.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object D(kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.o3.D(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.c2
    public Object E(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new l3(null), continuation);
        SnsMethodCalculate.markEndTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        return objG;
    }

    @Override // jz3.v0
    public View Q(int i16) {
        SnsMethodCalculate.markStartTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView = this.f285077s1;
        SnsMethodCalculate.markEndTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        return maskImageWithLivePhotoTagView;
    }

    public final List T(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("getMediaList$plugin_sns_release", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        kotlin.jvm.internal.o.g(timeLineObject, "<this>");
        r50 r50Var = timeLineObject.ContentObj;
        LinkedList linkedList = r50Var != null ? r50Var.f408750h : null;
        kotlin.jvm.internal.o.d(linkedList);
        SnsMethodCalculate.markEndTimeMs("getMediaList$plugin_sns_release", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        return linkedList;
    }

    public final void U(ViewGroup.LayoutParams layoutParams) {
        nz3.p pVarK;
        TimeLineObject timeLineObjectM1;
        SnsMethodCalculate.markStartTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null || (timeLineObjectM1 = pVarK.m1()) == null) {
            SnsMethodCalculate.markEndTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
            return;
        }
        if (T(timeLineObjectM1).isEmpty()) {
            w("MicroMsg.Improve.SinglePhotoTimelineItem", "updateParam error for empty media list!");
            SnsMethodCalculate.markEndTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
            return;
        }
        q84 media = (q84) T(timeLineObjectM1).get(0);
        int i16 = zz3.a.f448471a;
        SnsMethodCalculate.markStartTimeMs("calculateSinglePhotoSize", "com.tencent.mm.plugin.sns.ui.item.improve.calculate.TimelineSizeCalculator");
        kotlin.jvm.internal.o.g(media, "media");
        s84 s84Var = media.f408109p;
        float f16 = s84Var.f409681d;
        float f17 = s84Var.f409682e;
        float f18 = zz3.a.f448471a;
        float f19 = f18 / f16;
        float f26 = f18 / f17;
        if (f19 > f26) {
            f19 = f26;
        }
        float f27 = f16 * f19;
        float f28 = f17 * f19;
        float f29 = zz3.a.f448472b;
        if (f27 < f29) {
            float f36 = (f29 * 1.0f) / f27;
            f27 *= f36;
            f28 *= f36;
        }
        if (f28 < f29) {
            float f37 = (f29 * 1.0f) / f28;
            f27 *= f37;
            f28 *= f37;
        }
        if (f27 > f18) {
            f27 = f18;
        }
        if (f28 <= f18) {
            f18 = f28;
        }
        Size size = new Size((int) f27, (int) f18);
        SnsMethodCalculate.markEndTimeMs("calculateSinglePhotoSize", "com.tencent.mm.plugin.sns.ui.item.improve.calculate.TimelineSizeCalculator");
        layoutParams.width = size.getWidth();
        layoutParams.height = size.getHeight();
        x("MicroMsg.Improve.SinglePhotoTimelineItem", "width:" + size.getWidth() + " height:" + size.getHeight());
        SnsMethodCalculate.markEndTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // jz3.v0, kz3.f1, jz3.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(c75.s0 r18, pz3.a r19, int r20, boolean r21, kotlin.coroutines.Continuation r22) {
        /*
            r17 = this;
            r6 = r17
            r0 = r22
            java.lang.String r7 = "onBindViewHolder"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            boolean r1 = r0 instanceof jz3.m3
            if (r1 == 0) goto L1f
            r1 = r0
            jz3.m3 r1 = (jz3.m3) r1
            int r2 = r1.f285053h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1f
            int r2 = r2 - r3
            r1.f285053h = r2
            goto L24
        L1f:
            jz3.m3 r1 = new jz3.m3
            r1.<init>(r6, r0)
        L24:
            r5 = r1
            java.lang.Object r0 = r5.f285051f
            uh5.a r9 = uh5.a.f373049d
            int r1 = r5.f285053h
            r2 = 1
            if (r1 == 0) goto L48
            if (r1 != r2) goto L3d
            java.lang.Object r1 = r5.f285050e
            pz3.a r1 = (pz3.a) r1
            java.lang.Object r2 = r5.f285049d
            jz3.o3 r2 = (jz3.o3) r2
            kotlin.ResultKt.throwOnFailure(r0)
            r10 = r1
            goto La6
        L3d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            throw r0
        L48:
            kotlin.ResultKt.throwOnFailure(r0)
            java.util.ArrayList r0 = kz3.f1.J(r17)
            java.util.Iterator r0 = r0.iterator()
        L53:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L64
            java.lang.Object r1 = r0.next()
            kz3.g r1 = (kz3.g) r1
            boolean r3 = r1 instanceof kz3.c1
            if (r3 == 0) goto L53
            goto L65
        L64:
            r1 = 0
        L65:
            if (r1 != 0) goto L89
            java.util.ArrayList r0 = r17.getClickInstanceList()
            kz3.c1 r1 = new kz3.c1
            android.content.Context r3 = r17.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            r1.<init>(r3)
            com.tencent.mm.plugin.sns.ui.MaskImageView r11 = r6.f285076r1
            r12 = 0
            r13 = 1
            r14 = 0
            r15 = 10
            r16 = 0
            r10 = r1
            kz3.g.l(r10, r11, r12, r13, r14, r15, r16)
            r0.add(r1)
        L89:
            r5.f285049d = r6
            r10 = r19
            r5.f285050e = r10
            r5.f285053h = r2
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            java.lang.Object r0 = super.c(r1, r2, r3, r4, r5)
            if (r0 != r9) goto La5
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            return r9
        La5:
            r2 = r6
        La6:
            com.tencent.mm.plugin.sns.ui.kg r0 = com.tencent.mm.plugin.sns.ui.lg.f159735c
            com.tencent.mm.plugin.sns.ui.MaskImageView r1 = r2.f285076r1
            r2 = 0
            nz3.p r3 = r10.k()
            r0.d(r1, r2, r3)
            oh5.f0 r0 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.o3.c(c75.s0, pz3.a, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.c2
    public QPictureView getTagImgView() {
        SnsMethodCalculate.markStartTimeMs("getTagImgView", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        MaskImageView maskImageView = this.f285076r1;
        SnsMethodCalculate.markEndTimeMs("getTagImgView", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        return maskImageView;
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        return 37;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // jz3.v0, jz3.g2, jz3.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            java.lang.String r0 = "onViewRecycled"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r7 instanceof jz3.n3
            if (r2 == 0) goto L1b
            r2 = r7
            jz3.n3 r2 = (jz3.n3) r2
            int r3 = r2.f285069g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f285069g = r3
            goto L20
        L1b:
            jz3.n3 r2 = new jz3.n3
            r2.<init>(r6, r7)
        L20:
            java.lang.Object r7 = r2.f285067e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f285069g
            r5 = 1
            if (r4 == 0) goto L3e
            if (r4 != r5) goto L33
            java.lang.Object r2 = r2.f285066d
            jz3.o3 r2 = (jz3.o3) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L50
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r7
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            r2.f285066d = r6
            r2.f285069g = r5
            java.lang.Object r7 = super.h(r2)
            if (r7 != r3) goto L4f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L4f:
            r2 = r6
        L50:
            com.tencent.mm.plugin.sns.ui.MaskImageView r7 = r2.f285076r1
            if (r7 == 0) goto L57
            r7.n()
        L57:
            oh5.f0 r7 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.o3.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView = new MaskImageWithLivePhotoTagView(context);
        this.f285077s1 = maskImageWithLivePhotoTagView;
        this.f285076r1 = maskImageWithLivePhotoTagView.getImageView();
        MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView2 = this.f285077s1;
        this.f285078t1 = maskImageWithLivePhotoTagView2 != null ? maskImageWithLivePhotoTagView2.getLivePhotoTagView() : null;
        MaskImageView maskImageView = this.f285076r1;
        if (maskImageView != null) {
            maskImageView.setScaleType(y45.i2.CENTER_CROP);
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
        U(layoutParams);
        MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView3 = this.f285077s1;
        kotlin.jvm.internal.o.d(maskImageWithLivePhotoTagView3);
        oh5.l lVar = new oh5.l(maskImageWithLivePhotoTagView3, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        return "SinglePhotoTimelineItem";
    }

    @Override // jz3.g2
    public void o() {
        SnsMethodCalculate.markStartTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
        super.o();
        MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView = this.f285077s1;
        ViewGroup.LayoutParams layoutParams = maskImageWithLivePhotoTagView != null ? maskImageWithLivePhotoTagView.getLayoutParams() : null;
        if (layoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
            return;
        }
        U(layoutParams);
        MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView2 = this.f285077s1;
        if (maskImageWithLivePhotoTagView2 != null) {
            maskImageWithLivePhotoTagView2.setLayoutParams(layoutParams);
        }
        MaskImageView maskImageView = this.f285076r1;
        if (maskImageView != null) {
            maskImageView.setImageDrawable(this.f285075q1);
        }
        View view = this.f285078t1;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/SinglePhotoImproveTimelineItem", "customLayoutMeasureForReuse", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/item/SinglePhotoImproveTimelineItem", "customLayoutMeasureForReuse", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem");
    }
}

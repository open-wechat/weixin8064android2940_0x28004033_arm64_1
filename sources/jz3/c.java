package jz3;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.coroutines.Continuation;
import wq4.q84;

/* loaded from: classes4.dex */
public final class c extends v0 implements com.tencent.mm.plugin.sns.model.h0 {

    /* renamed from: q1, reason: collision with root package name */
    public FrameLayout f284939q1;

    /* renamed from: r1, reason: collision with root package name */
    public View f284940r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // jz3.c2
    public Object E(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        return bool;
    }

    @Override // jz3.v0
    public View Q(int i16) {
        SnsMethodCalculate.markStartTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        View view = this.f284940r1;
        SnsMethodCalculate.markEndTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        return view;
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
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            boolean r1 = r0 instanceof jz3.a
            if (r1 == 0) goto L1f
            r1 = r0
            jz3.a r1 = (jz3.a) r1
            int r2 = r1.f284896g
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1f
            int r2 = r2 - r3
            r1.f284896g = r2
            goto L24
        L1f:
            jz3.a r1 = new jz3.a
            r1.<init>(r6, r0)
        L24:
            r5 = r1
            java.lang.Object r0 = r5.f284894e
            uh5.a r9 = uh5.a.f373049d
            int r1 = r5.f284896g
            r2 = 1
            if (r1 == 0) goto L44
            if (r1 != r2) goto L39
            java.lang.Object r1 = r5.f284893d
            jz3.c r1 = (jz3.c) r1
            kotlin.ResultKt.throwOnFailure(r0)
            goto Lce
        L39:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            throw r0
        L44:
            kotlin.ResultKt.throwOnFailure(r0)
            java.util.ArrayList r0 = kz3.f1.J(r17)
            java.util.Iterator r0 = r0.iterator()
        L4f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L60
            java.lang.Object r1 = r0.next()
            kz3.g r1 = (kz3.g) r1
            boolean r3 = r1 instanceof kz3.z0
            if (r3 == 0) goto L4f
            goto L61
        L60:
            r1 = 0
        L61:
            if (r1 != 0) goto L85
            kz3.z0 r0 = new kz3.z0
            android.content.Context r1 = r17.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            r0.<init>(r1)
            android.view.View r11 = r6.f284940r1
            r12 = 0
            r13 = 1
            r14 = 0
            r15 = 10
            r16 = 0
            r10 = r0
            kz3.g.l(r10, r11, r12, r13, r14, r15, r16)
            java.util.ArrayList r1 = r17.getClickInstanceList()
            r1.add(r0)
        L85:
            java.lang.Class<lq1.x> r0 = lq1.x.class
            bv4.m r0 = bv4.n0.c(r0)
            lq1.x r0 = (lq1.x) r0
            nz3.p r1 = r19.k()
            java.lang.String r1 = r1.f1()
            gr1.f r0 = (gr1.f) r0
            r3 = 12076(0x2f2c, float:1.6922E-41)
            java.lang.String r4 = "BrowseOtherFeedCount"
            r0.ga(r3, r4, r1)
            com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherItemLoadHandle r0 = com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherItemLoadHandle.INSTANCE
            nz3.p r1 = r19.k()
            com.tencent.mm.plugin.sns.storage.SnsInfo r1 = r1.g1()
            android.view.View r3 = r6.f284940r1
            java.lang.String r4 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.o.e(r3, r4)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            r0.handle(r1, r3)
            r5.f284893d = r6
            r5.f284896g = r2
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            java.lang.Object r0 = super.c(r1, r2, r3, r4, r5)
            if (r0 != r9) goto Lcd
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            return r9
        Lcd:
            r1 = r6
        Lce:
            com.tencent.mm.plugin.sns.model.m0 r0 = com.tencent.mm.plugin.sns.model.l4.Zb()
            r0.c(r1)
            oh5.f0 r0 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.c.c(c75.s0, pz3.a, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        return 1;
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
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r7 instanceof jz3.b
            if (r2 == 0) goto L1b
            r2 = r7
            jz3.b r2 = (jz3.b) r2
            int r3 = r2.f284922g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f284922g = r3
            goto L20
        L1b:
            jz3.b r2 = new jz3.b
            r2.<init>(r6, r7)
        L20:
            java.lang.Object r7 = r2.f284920e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f284922g
            r5 = 1
            if (r4 == 0) goto L3e
            if (r4 != r5) goto L33
            java.lang.Object r2 = r2.f284919d
            jz3.c r2 = (jz3.c) r2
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
            r2.f284919d = r6
            r2.f284922g = r5
            java.lang.Object r7 = super.h(r2)
            if (r7 != r3) goto L4f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L4f:
            r2 = r6
        L50:
            com.tencent.mm.plugin.sns.model.m0 r7 = com.tencent.mm.plugin.sns.model.l4.Zb()
            r7.w(r2)
            oh5.f0 r7 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.c.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        c04.c cVar = c04.c.f18975a;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f284940r1 = cVar.b(context);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f284939q1 = frameLayout;
        frameLayout.addView(this.f284940r1);
        FrameLayout frameLayout2 = this.f284939q1;
        kotlin.jvm.internal.o.d(frameLayout2);
        oh5.l lVar = new oh5.l(frameLayout2, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        return "BizCardImproveTimelineItem";
    }

    @Override // jz3.g2
    public void o() {
        SnsMethodCalculate.markStartTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        super.o();
        pz3.a data = getData();
        nz3.p pVarK = data != null ? data.k() : null;
        if (pVarK == null) {
            FrameLayout frameLayout = this.f284939q1;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
            return;
        }
        FrameLayout frameLayout2 = this.f284939q1;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        q84 q84Var = (q84) pVarK.m1().ContentObj.f408750h.get(1);
        c04.c cVar = c04.c.f18975a;
        View view = this.f284940r1;
        kotlin.jvm.internal.o.d(view);
        kotlin.jvm.internal.o.d(q84Var);
        cVar.f(view, q84Var, pVarK.m1().publicUserName, pVarK.m1().ContentObj.f408748f, pVarK.m1().ContentObj.f408753n.f408067r);
        SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        pz3.a data = getData();
        if (data == null || (pVarK = data.k()) == null) {
            SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
            return;
        }
        if (pVarK.m1().ContentObj.f408750h.size() <= 1) {
            SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        } else if (!kotlin.jvm.internal.o.b(((q84) pVarK.m1().ContentObj.f408750h.get(1)).f408099d, str)) {
            SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        } else {
            o();
            SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        }
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem");
    }
}

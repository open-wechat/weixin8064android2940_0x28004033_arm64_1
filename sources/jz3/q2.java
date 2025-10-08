package jz3;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.sns.ui.MaskImageWithLivePhotoTagView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.q84;

/* loaded from: classes4.dex */
public final class q2 extends v0 {

    /* renamed from: q1, reason: collision with root package name */
    public f04.b f285093q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // jz3.c2
    public boolean B() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("enableRepeatLoad", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        f04.b bVar = this.f285093q1;
        boolean z17 = false;
        if (bVar != null) {
            SnsMethodCalculate.markStartTimeMs("isAllImgViewAttached", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
            Iterator<T> it = bVar.getChildList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    SnsMethodCalculate.markEndTimeMs("isAllImgViewAttached", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
                    z16 = true;
                    break;
                }
                View view = (View) it.next();
                if ((view instanceof MaskImageWithLivePhotoTagView) && !((MaskImageWithLivePhotoTagView) view).getImageView().E) {
                    SnsMethodCalculate.markEndTimeMs("isAllImgViewAttached", "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout");
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                z17 = true;
            }
        }
        boolean z18 = !z17;
        SnsMethodCalculate.markEndTimeMs("enableRepeatLoad", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        return z18;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // jz3.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object D(kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.q2.D(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.c2
    public Object E(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new o2(null), continuation);
        SnsMethodCalculate.markEndTimeMs("loadCustomItemInfo", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        return objG;
    }

    @Override // jz3.v0
    public View Q(int i16) {
        SnsMethodCalculate.markStartTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        f04.b bVar = this.f285093q1;
        View childAt = bVar != null ? bVar.getChildAt(i16) : null;
        SnsMethodCalculate.markEndTimeMs("getPositionView", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        return childAt;
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        return 36;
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
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r7 instanceof jz3.p2
            if (r2 == 0) goto L1b
            r2 = r7
            jz3.p2 r2 = (jz3.p2) r2
            int r3 = r2.f285084g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f285084g = r3
            goto L20
        L1b:
            jz3.p2 r2 = new jz3.p2
            r2.<init>(r6, r7)
        L20:
            java.lang.Object r7 = r2.f285082e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f285084g
            r5 = 1
            if (r4 == 0) goto L3e
            if (r4 != r5) goto L33
            java.lang.Object r2 = r2.f285081d
            jz3.q2 r2 = (jz3.q2) r2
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
            r2.f285081d = r6
            r2.f285084g = r5
            java.lang.Object r7 = super.h(r2)
            if (r7 != r3) goto L4f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L4f:
            r2 = r6
        L50:
            f04.b r7 = r2.f285093q1
            if (r7 == 0) goto L6b
            java.lang.String r2 = "release"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveMultiPhotoLayout"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            rd5.u0 r4 = rd5.t0.f344539d
            f04.a r5 = new f04.a
            r5.<init>(r7)
            rd5.t0 r4 = (rd5.t0) r4
            r4.g(r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
        L6b:
            oh5.f0 r7 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.q2.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        if (this.f285093q1 == null) {
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f285093q1 = new f04.b(context);
        }
        List<q84> mediaList = getMediaList();
        f04.b bVar = this.f285093q1;
        if (bVar != null) {
            bVar.b(mediaList != null ? mediaList.size() : 0);
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams.f6566g = 0;
        f04.b bVar2 = this.f285093q1;
        kotlin.jvm.internal.o.d(bVar2);
        oh5.l lVar = new oh5.l(bVar2, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        StringBuilder sb6 = new StringBuilder("MultiPhotoImproveTimelineItem-");
        List<q84> mediaList = getMediaList();
        sb6.append(mediaList != null ? Integer.valueOf(mediaList.size()) : null);
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        return string;
    }

    @Override // jz3.g2
    public void o() {
        SnsMethodCalculate.markStartTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        super.o();
        List<q84> mediaList = getMediaList();
        f04.b bVar = this.f285093q1;
        if (bVar != null) {
            bVar.b(mediaList != null ? mediaList.size() : 0);
        }
        StringBuilder sb6 = new StringBuilder("width:");
        f04.b bVar2 = this.f285093q1;
        sb6.append(bVar2 != null ? Integer.valueOf(bVar2.getWidth()) : null);
        sb6.append(" height:");
        f04.b bVar3 = this.f285093q1;
        sb6.append(bVar3 != null ? Integer.valueOf(bVar3.getHeight()) : null);
        x("MicroMsg.Improve.MultiPhotoTimelineItem", sb6.toString());
        SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
        super.onDetachedFromWindow();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.improve.item.MultiPhotoImproveTimelineItem");
    }
}

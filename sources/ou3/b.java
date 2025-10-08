package ou3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer;

/* loaded from: classes4.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FeedbackItemContainer f322517d;

    public b(FeedbackItemContainer feedbackItemContainer) {
        this.f322517d = feedbackItemContainer;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r13) {
        /*
            r12 = this;
            java.lang.String r0 = "onClick"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer$mItemClickListener$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackItemContainer$mItemClickListener$1"
            java.lang.String r3 = "android/view/View$OnClickListener"
            java.lang.String r4 = "onClick"
            java.lang.String r5 = "(Landroid/view/View;)V"
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r6.add(r13)
            java.lang.Object[] r7 = r6.toArray()
            r6.clear()
            r6 = r12
            ie0.a.b(r2, r3, r4, r5, r6, r7)
            java.lang.String r2 = "(Landroid/view/View;)V"
            java.lang.String r3 = "android/view/View$OnClickListener"
            java.lang.String r4 = "com/tencent/mm/plugin/sns/ad/timeline/feedback/improve/FeedbackItemContainer$mItemClickListener$1"
            if (r13 != 0) goto L33
            ie0.a.h(r12, r4, r3, r0, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L33:
            boolean r5 = r13.isSelected()
            r5 = r5 ^ 1
            r13.setSelected(r5)
            int r5 = com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer.f153468s
            java.lang.String r5 = "access$getMItemSelectChangedListener$p"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer r7 = r12.f322517d
            ou3.a r7 = r7.f153475m
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            if (r7 == 0) goto Lc0
            ou3.e r7 = (ou3.e) r7
            java.lang.String r5 = "onSelectChange"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer$mOnItemSelectChangedListener$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            java.lang.String r8 = "access$hasSelectedItem"
            java.lang.String r9 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r9)
            ou3.h r7 = r7.f322520a
            boolean r10 = r7.c()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)
            java.lang.String r8 = "access$updateSubmitBtnStyle"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r9)
            r7.d(r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)
            java.lang.String r8 = "doOnSelectChange"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r9)
            mu3.i r7 = r7.f322525c
            if (r7 == 0) goto L98
            r10 = 2131319313(0x7f095a11, float:1.8257189E38)
            java.lang.Object r10 = r13.getTag(r10)
            r11 = 5
            r7.b(r13, r11, r10)
            boolean r13 = r10 instanceof nu3.c
            if (r13 == 0) goto L98
            nu3.c r10 = (nu3.c) r10
            java.lang.String r13 = r10.f314772b
            java.lang.String r7 = "mReason"
            kotlin.jvm.internal.o.f(r13, r7)
            int r7 = r10.f314771a
            goto L9b
        L98:
            java.lang.String r13 = ""
            r7 = -1
        L9b:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "onSelectChange, reason="
            r10.<init>(r11)
            r10.append(r13)
            java.lang.String r13 = ", id="
            r10.append(r13)
            r10.append(r7)
            java.lang.String r13 = r10.toString()
            int r7 = uk.b.f373543a
            r7 = 0
            java.lang.String r10 = "FeedbackNewStyleDisplayer"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r13, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
        Lc0:
            ie0.a.h(r12, r4, r3, r0, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ou3.b.onClick(android.view.View):void");
    }
}

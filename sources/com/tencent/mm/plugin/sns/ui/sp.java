package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.r84;

/* loaded from: classes4.dex */
public class sp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp f160601d;

    public sp(pp ppVar) {
        this.f160601d = ppVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        bv3.r0 r0VarC;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "showCommentBtn", null);
        pp ppVar = this.f160601d;
        l1 l1Var = ppVar.f160244b;
        l1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("freeLikeActionLock", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        l1Var.f159691f = false;
        SnsMethodCalculate.markEndTimeMs("freeLikeActionLock", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        View view2 = ppVar.E;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        if (view2 == view) {
            ppVar.y();
        } else {
            SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            ppVar.F = true;
            SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        }
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        ppVar.E = view;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        IListener iListener = com.tencent.mm.plugin.sns.abtest.a.f152811b;
        SnsMethodCalculate.markStartTimeMs("clearNotInterestMenu", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        SnsMethodCalculate.markEndTimeMs("clearNotInterestMenu", "com.tencent.mm.plugin.sns.abtest.NotInteresetABTestManager");
        if (!(view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineBaseAdapter", "showCommentBtn err1", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$4");
            return;
        }
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
        TimeLineObject timeLineObject = baseViewHolder.timeLineObject;
        MMActivity mMActivity = ppVar.f160251i;
        if (timeLineObject != null && timeLineObject.ContentObj.f408747e == 21) {
            r84 r84Var = baseViewHolder.f159369h0;
            if (!nt0.w1.s().equals(baseViewHolder.timeLineObject.UserName) && (r84Var == null || r84Var.D == 0)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "snsCommentFix showTipsDialog.", null);
                ww3.d.a(mMActivity, baseViewHolder.T.g(0));
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$4");
                return;
            }
        }
        if (baseViewHolder.isAd) {
            String str = baseViewHolder.f159366g;
            mt3.a1 a1Var = ppVar.f160244b.f159688c;
            SnsMethodCalculate.markStartTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            try {
                r0VarC = nu3.b.c(com.tencent.mm.plugin.sns.model.l4.ic().J1(str), true, view, a1Var);
                SnsMethodCalculate.markEndTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            } catch (Throwable unused) {
                SnsMethodCalculate.markEndTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
                r0VarC = null;
            }
            bv3.t0.a(r0VarC);
        }
        if (mMActivity instanceof q4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "snsCommentFix addCommentView.", null);
            ((q4) mMActivity).F5(view);
        } else {
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            q4 q4Var = ppVar.f160268z;
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            if (q4Var != null) {
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                q4 q4Var2 = ppVar.f160268z;
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                q4Var2.F5(view);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$4");
    }
}

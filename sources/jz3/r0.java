package jz3;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class r0 extends i2 {

    /* renamed from: p1, reason: collision with root package name */
    public TextView f285095p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // jz3.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object E(kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.r0.E(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem");
        return 22;
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem");
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        int iH = is4.a.h(getContext(), R.dimen.f36506cn);
        int iM = m(18);
        appCompatTextView.setPadding(iH, iM, iH, iM);
        appCompatTextView.setTextColor(is4.a.d(getContext(), R.color.BW_0_Alpha_0_9));
        appCompatTextView.setTextSize(0, is4.a.p(getContext(), R.dimen.f36736j4));
        appCompatTextView.setBackground(is4.a.i(getContext(), R.drawable.b26));
        appCompatTextView.setMaxLines(1);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
        this.f285095p1 = appCompatTextView;
        oh5.l lVar = new oh5.l(appCompatTextView, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem");
        return "FoldImproveTimelineItem";
    }

    @Override // jz3.g2
    public void q() {
        SnsMethodCalculate.markStartTimeMs("layoutCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem");
        getCommentContainer().setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("layoutCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem");
    }

    @Override // jz3.g2
    public void t() {
        SnsMethodCalculate.markStartTimeMs("loadContentView", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem");
        getContentText().setVisibility(8);
        View addressStub = getAddressStub();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(addressStub, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/FoldImproveTimelineItem", "loadContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        addressStub.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(addressStub, "com/tencent/mm/plugin/sns/ui/improve/item/FoldImproveTimelineItem", "loadContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getCommentImage().setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("loadContentView", "com.tencent.mm.plugin.sns.ui.improve.item.FoldImproveTimelineItem");
    }
}

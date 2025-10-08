package ou3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class g implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f322522d;

    public g(h hVar) {
        this.f322522d = hVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        FeedbackItemContainer feedbackItemContainerB;
        View viewC;
        FeedbackItemContainer feedbackItemContainerB2;
        ViewGroup.LayoutParams layoutParams;
        FeedbackItemContainer feedbackItemContainerB3;
        SnsMethodCalculate.markStartTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer$updateView$1");
        h hVar = this.f322522d;
        j jVarA = h.a(hVar);
        int defaultPanelWidth = 0;
        if ((jVarA == null || (feedbackItemContainerB3 = jVarA.b()) == null || feedbackItemContainerB3.getVisibility() != 0) ? false : true) {
            j jVarA2 = h.a(hVar);
            if (jVarA2 != null && (feedbackItemContainerB2 = jVarA2.b()) != null && (layoutParams = feedbackItemContainerB2.getLayoutParams()) != null) {
                defaultPanelWidth = layoutParams.width;
            }
            int i36 = uk.b.f373543a;
            m2.j("FeedbackNewStyleDisplayer", "topLayWidth = SelectItemContainer.w", null);
        } else {
            j jVarA3 = h.a(hVar);
            if (jVarA3 != null && (feedbackItemContainerB = jVarA3.b()) != null) {
                defaultPanelWidth = feedbackItemContainerB.getDefaultPanelWidth();
            }
            int i37 = uk.b.f373543a;
            m2.j("FeedbackNewStyleDisplayer", "topLayWidth = defaultW", null);
        }
        j jVarA4 = h.a(hVar);
        ViewGroup.LayoutParams layoutParams2 = (jVarA4 == null || (viewC = jVarA4.c()) == null) ? null : viewC.getLayoutParams();
        if (defaultPanelWidth > 0 && layoutParams2 != null && layoutParams2.width != defaultPanelWidth) {
            m2.j("FeedbackNewStyleDisplayer", "onLayoutChange, topLayoutWidth=" + defaultPanelWidth + ", topLayoutParamsW=" + Integer.valueOf(layoutParams2.width), null);
            layoutParams2.width = defaultPanelWidth;
            j jVarA5 = h.a(hVar);
            View viewC2 = jVarA5 != null ? jVarA5.c() : null;
            if (viewC2 != null) {
                viewC2.setLayoutParams(layoutParams2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStyleDisplayer$updateView$1");
    }
}

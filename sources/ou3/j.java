package ou3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackItemContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public TextView f322540a;

    /* renamed from: b, reason: collision with root package name */
    public View f322541b;

    /* renamed from: c, reason: collision with root package name */
    public View f322542c;

    /* renamed from: d, reason: collision with root package name */
    public View f322543d;

    /* renamed from: e, reason: collision with root package name */
    public FeedbackItemContainer f322544e;

    /* renamed from: f, reason: collision with root package name */
    public View f322545f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f322546g;

    /* renamed from: h, reason: collision with root package name */
    public View f322547h;

    public final TextView a() {
        SnsMethodCalculate.markStartTimeMs("getMFeedbackSubmitBtn", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
        TextView textView = this.f322540a;
        SnsMethodCalculate.markEndTimeMs("getMFeedbackSubmitBtn", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
        return textView;
    }

    public final FeedbackItemContainer b() {
        SnsMethodCalculate.markStartTimeMs("getMSelectItemContainer", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
        FeedbackItemContainer feedbackItemContainer = this.f322544e;
        SnsMethodCalculate.markEndTimeMs("getMSelectItemContainer", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
        return feedbackItemContainer;
    }

    public final View c() {
        SnsMethodCalculate.markStartTimeMs("getMTopLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
        View view = this.f322541b;
        SnsMethodCalculate.markEndTimeMs("getMTopLayout", "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackPanelViewBuilder$ViewHolder");
        return view;
    }
}

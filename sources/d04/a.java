package d04;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineCommentView f207340d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(TimelineCommentView timelineCommentView) {
        super(0);
        this.f207340d = timelineCommentView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$commentLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$commentLayout$2");
        TimelineCommentView timelineCommentView = this.f207340d;
        LinearLayout linearLayout = new LinearLayout(timelineCommentView.getContext());
        linearLayout.setOrientation(1);
        timelineCommentView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$commentLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$commentLayout$2");
        return linearLayout;
    }
}

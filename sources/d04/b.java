package d04;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineCommentView f207341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(TimelineCommentView timelineCommentView) {
        super(0);
        this.f207341d = timelineCommentView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$divider$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$divider$2");
        TimelineCommentView timelineCommentView = this.f207341d;
        View view = new View(timelineCommentView.getContext());
        view.setBackgroundColor(is4.a.d(timelineCommentView.getContext(), R.color.a4m));
        timelineCommentView.addView(view, 1, new ViewGroup.LayoutParams(-1, 1));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$divider$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$divider$2");
        return view;
    }
}

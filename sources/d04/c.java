package d04;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsLikesTextView;
import com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineCommentView f207342d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TimelineCommentView timelineCommentView) {
        super(0);
        this.f207342d = timelineCommentView;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$likeLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$likeLayout$2");
        TimelineCommentView timelineCommentView = this.f207342d;
        SnsLikesTextView snsLikesTextView = new SnsLikesTextView(timelineCommentView.getContext(), null);
        snsLikesTextView.setGravity(16);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        int iF = is4.a.f(timelineCommentView.getContext(), R.dimen.aaj);
        int iF2 = is4.a.f(timelineCommentView.getContext(), R.dimen.f36735j3);
        int iF3 = is4.a.f(timelineCommentView.getContext(), R.dimen.f36380f);
        snsLikesTextView.setPadding(iF, iF3, iF2, iF3);
        timelineCommentView.addView(snsLikesTextView, 0, layoutParams);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$likeLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView$likeLayout$2");
        return snsLikesTextView;
    }
}

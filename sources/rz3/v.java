package rz3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsLikesTextView;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.p5;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInteractionLayout f351217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ImproveInteractionLayout improveInteractionLayout) {
        super(0);
        this.f351217d = improveInteractionLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$likeLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$likeLayout$2");
        ImproveInteractionLayout improveInteractionLayout = this.f351217d;
        SnsLikesTextView snsLikesTextView = (SnsLikesTextView) improveInteractionLayout.findViewById(R.id.hbr);
        snsLikesTextView.setClickable(true);
        snsLikesTextView.setLikedTextTouchListener(new p5());
        snsLikesTextView.setClickableCallBack(improveInteractionLayout.getCallback());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$likeLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$likeLayout$2");
        return snsLikesTextView;
    }
}

package rz3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveCommentView f351172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ImproveCommentView improveCommentView) {
        super(0);
        this.f351172d = improveCommentView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView$contentTv$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView$contentTv$2");
        ImproveTextView improveTextView = (ImproveTextView) this.f351172d.findViewById(R.id.c6p);
        improveTextView.setLineSpacing(is4.a.a(r2.getContext(), 4.5f), 1.0f);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView$contentTv$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView$contentTv$2");
        return improveTextView;
    }
}

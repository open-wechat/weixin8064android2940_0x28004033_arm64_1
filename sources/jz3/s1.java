package jz3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f285105d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f285106e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(Context context, w1 w1Var) {
        super(0);
        this.f285105d = context;
        this.f285106e = w1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$debugLabel$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$debugLabel$2");
        Context context = this.f285105d;
        ImproveTextView improveTextView = new ImproveTextView(context);
        improveTextView.setTextSize(0, is4.a.p(context, R.dimen.f36708ia));
        improveTextView.setId(R.id.n97);
        improveTextView.setBackgroundColor(is4.a.d(context, R.color.f35373ac));
        w1 w1Var = this.f285106e;
        improveTextView.setPadding(0, w1Var.m(1), 0, w1Var.m(1));
        improveTextView.setTextColor(is4.a.d(context, R.color.FG_0));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$debugLabel$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$debugLabel$2");
        return improveTextView;
    }
}

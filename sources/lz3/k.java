package lz3;

import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveItemFooter f301557d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ImproveItemFooter improveItemFooter) {
        super(0);
        this.f301557d = improveItemFooter;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadFinderPostView$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadFinderPostView$1$1");
        ImproveItemFooter.d(this.f301557d).setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadFinderPostView$1$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadFinderPostView$1$1");
        return f0Var;
    }
}

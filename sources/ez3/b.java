package ez3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.ad;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveUnreadTierView f224693d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ImproveUnreadTierView improveUnreadTierView) {
        super(0);
        this.f224693d = improveUnreadTierView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$lazyInflate$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$lazyInflate$2");
        ImproveUnreadTierView improveUnreadTierView = this.f224693d;
        ad.b(improveUnreadTierView.getContext()).inflate(R.layout.cul, improveUnreadTierView);
        Boolean bool = Boolean.TRUE;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$lazyInflate$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$lazyInflate$2");
        return bool;
    }
}

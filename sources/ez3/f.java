package ez3;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveUnreadTierView f224701d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ImproveUnreadTierView improveUnreadTierView) {
        super(0);
        this.f224701d = improveUnreadTierView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$unreadTipView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$unreadTipView$2");
        ViewGroup viewGroup = (ViewGroup) this.f224701d.findViewById(R.id.ncf);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$unreadTipView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$unreadTipView$2");
        return viewGroup;
    }
}

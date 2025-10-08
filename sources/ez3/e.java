package ez3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.StoryAvatarDotsView;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveUnreadTierView f224700d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ImproveUnreadTierView improveUnreadTierView) {
        super(0);
        this.f224700d = improveUnreadTierView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$unreadAvatarView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$unreadAvatarView$2");
        StoryAvatarDotsView storyAvatarDotsView = (StoryAvatarDotsView) this.f224700d.findViewById(R.id.nce);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$unreadAvatarView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$unreadAvatarView$2");
        return storyAvatarDotsView;
    }
}

package tf2;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.music.FinderFollowTopicHeaderView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import fk2.f3;
import java.util.ArrayList;
import tw4.u7;
import wq4.bb2;
import wq4.sr2;

/* loaded from: classes2.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFollowTopicHeaderView f364213d;

    public h(FinderFollowTopicHeaderView finderFollowTopicHeaderView) {
        this.f364213d = finderFollowTopicHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderObject feedObject;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$copyrightRestrictionListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderFollowTopicHeaderView finderFollowTopicHeaderView = this.f364213d;
        sr2 finderBgmInfo = finderFollowTopicHeaderView.getFinderBgmInfo();
        Integer numValueOf = null;
        if ((finderBgmInfo != null ? (bb2) finderBgmInfo.getCustom(1) : null) != null) {
            u7.makeText(finderFollowTopicHeaderView.getContext(), R.string.cn0, 0).show();
        } else {
            u7.makeText(finderFollowTopicHeaderView.getContext(), R.string.cmz, 0).show();
        }
        f3 f3Var = (f3) n0.c(f3.class);
        Context context = finderFollowTopicHeaderView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderItem originFeed = finderFollowTopicHeaderView.getOriginFeed();
        if (originFeed != null && (feedObject = originFeed.getFeedObject()) != null) {
            numValueOf = Integer.valueOf(feedObject.getFollow_feed_count());
        }
        f3Var.Me(context, 2, 4, numValueOf);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$copyrightRestrictionListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

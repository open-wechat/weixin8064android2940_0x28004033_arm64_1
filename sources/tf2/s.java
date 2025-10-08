package tf2;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.music.FinderFollowTopicHeaderView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderVideoViewForTopic;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fk2.f3;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFollowTopicHeaderView f364232d;

    public s(FinderFollowTopicHeaderView finderFollowTopicHeaderView) {
        this.f364232d = finderFollowTopicHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderObject feedObject;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$playVideoListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderFollowTopicHeaderView finderFollowTopicHeaderView = this.f364232d;
        FinderVideoViewForTopic videoView = finderFollowTopicHeaderView.getVideoView();
        if (videoView != null) {
            if (finderFollowTopicHeaderView.isFirstClickPlay) {
                finderFollowTopicHeaderView.setFirstClickPlay(false);
                videoView.setMute(false);
                videoView.a(0.0d, true);
            } else {
                videoView.play();
            }
            WeImageView weImageView = (WeImageView) finderFollowTopicHeaderView.findViewById(R.id.ftl);
            if (weImageView != null) {
                weImageView.setImageDrawable(gk.e(finderFollowTopicHeaderView.getContext(), R.raw.finder_music_follow_topic_pause_icon, is4.a.d(finderFollowTopicHeaderView.getContext(), R.color.FG_0)));
            }
            WeImageView weImageView2 = (WeImageView) finderFollowTopicHeaderView.findViewById(R.id.ftl);
            View.OnClickListener onClickListener = finderFollowTopicHeaderView.M;
            if (weImageView2 != null) {
                weImageView2.setOnClickListener(onClickListener);
            }
            finderFollowTopicHeaderView.setCurrentListener(onClickListener);
            f3 f3Var = (f3) n0.c(f3.class);
            Context context = finderFollowTopicHeaderView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            FinderItem originFeed = finderFollowTopicHeaderView.getOriginFeed();
            f3Var.Me(context, 2, 2, (originFeed == null || (feedObject = originFeed.getFeedObject()) == null) ? null : Integer.valueOf(feedObject.getFollow_feed_count()));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$playVideoListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package tf2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.music.FinderFollowTopicHeaderView;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFollowTopicHeaderView f364198d;

    public d(FinderFollowTopicHeaderView finderFollowTopicHeaderView) {
        this.f364198d = finderFollowTopicHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$bindOriginFeed$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u7.makeText(this.f364198d.getContext(), R.string.cxr, 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/music/FinderFollowTopicHeaderView$bindOriginFeed$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.finder.activity.topic.fragment;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.z;
import wq4.q04;
import y22.i;
import y22.n;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/topic/fragment/FinderTopicTabFragment;", "Lcom/tencent/mm/plugin/finder/activity/fragment/FinderActivityFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTopicTabFragment extends FinderActivityFragment {
    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return z.y0(new Class[]{jz.class, i.class});
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 22;
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment
    public FinderTabUIC d0(FragmentActivity activity) {
        o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) activity).a(n.class);
        o.f(c1VarA, "get(...)");
        return (FinderTabUIC) c1VarA;
    }

    public final String e0() {
        q04 q04Var;
        FinderTopicFeedLoader finderTopicFeedLoader = ((i) d05.z.f207384a.b(this).a(i.class)).f96477r;
        if (finderTopicFeedLoader == null) {
            o.o("feedLoader");
            throw null;
        }
        List<E> listOfType = finderTopicFeedLoader.getListOfType(BaseFinderFeed.class);
        if ((listOfType == 0 || listOfType.isEmpty()) || (q04Var = (q04) n0.Y(((BaseFinderFeed) listOfType.get(0)).getFeedObject().getMediaList(), 0)) == null) {
            return "";
        }
        return q04Var.getString(1) + q04Var.getString(19);
    }
}

package tl2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.m7;
import com.tencent.mm.plugin.finder.feed.model.FinderFavFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.q0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderFavFeedFragment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class g implements q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderFavFeedFragment f365447a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderFavFeedLoader f365448b;

    public g(FinderFavFeedFragment finderFavFeedFragment, FinderFavFeedLoader finderFavFeedLoader) {
        this.f365447a = finderFavFeedFragment;
        this.f365448b = finderFavFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderFavFeedFragment finderFavFeedFragment = this.f365447a;
        try {
            m7 m7Var = finderFavFeedFragment.f121571v;
            if (m7Var == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View viewP = m7Var.p();
            if (viewP != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fragment/FinderFavFeedFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewP, "com/tencent/mm/plugin/finder/ui/fragment/FinderFavFeedFragment$initOnCreate$1$1", "call", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                m7 m7Var2 = finderFavFeedFragment.f121571v;
                if (m7Var2 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                RecyclerView recyclerView = m7Var2.getRecyclerView();
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
                new FeedUpdateEvent().e();
            }
        } catch (IllegalStateException e16) {
            m2.n(this.f365448b.getF116508d(), e16, "view illegal stat", new Object[0]);
        }
    }
}

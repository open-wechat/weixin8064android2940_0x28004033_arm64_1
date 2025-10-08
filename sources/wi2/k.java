package wi2;

import ah0.v;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import pp2.d6;
import wq4.al2;

@cv4.b
/* loaded from: classes2.dex */
public final class k extends w {
    public final void aa(RecyclerView recyclerView, al2 contextObj) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        if (((w6) n0.c(w6.class)).Qd().N) {
            if (recyclerView.getTag(R.id.dkl) == null) {
                c75.o.b(recyclerView, new i(contextObj, this), j.f392209d);
                return;
            }
            m2.j("FinderGridPageFeedPreloader", "attachVideoExposeToPreload: return for commentScene=" + contextObj.getInteger(5), null);
        }
    }

    public final void da(c75.j item, al2 contextObj) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        if (((w6) n0.c(w6.class)).Qd().N) {
            c75.c cVar = item.f20381a;
            BaseFinderFeed baseFinderFeed = cVar instanceof BaseFinderFeed ? (BaseFinderFeed) cVar : null;
            if (baseFinderFeed != null && baseFinderFeed.h() == 4) {
                m2.j("FinderGridPageFeedPreloader", "itemExposeStartToPreload: commentScene=" + contextObj.getInteger(5) + ", nick=" + baseFinderFeed.getFeedObject().getFeedObject().getNickname() + ", id=" + v.t(baseFinderFeed.getItemId()), null);
                ((com.tencent.mm.plugin.finder.service.m2) ((d6) n0.c(d6.class))).da(baseFinderFeed.getFeedObject().getFeedObject(), contextObj.getInteger(5), 1);
            }
        }
    }
}

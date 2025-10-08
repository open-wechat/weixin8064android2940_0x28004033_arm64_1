package v00;

import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorWithoutAffinityUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWithoutAffinityUI;
import com.tencent.mm.plugin.finder.nearby.NearbyUI;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import java.util.HashMap;
import java.util.Map;
import ph5.b0;
import ph5.c0;
import y00.o0;

@cv4.b
/* loaded from: classes9.dex */
public final class u extends bv4.w implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public long f377693d;

    /* renamed from: e, reason: collision with root package name */
    public long f377694e;

    public Map aa() {
        HashMap map = new HashMap();
        map.put("Finder", c0.i(FinderHomeUI.class, FinderHomeAffinityUI.class));
        map.put("FinderNearby", b0.c(NearbyUI.class));
        map.put("FinderShare", b0.c(FinderShareFeedRelUI.class));
        map.put("FinderLive", b0.c(FinderLiveVisitorWithoutAffinityUI.class));
        map.put("FinderLiveAnchor", b0.c(FinderLiveAnchorWithoutAffinityUI.class));
        return map;
    }
}

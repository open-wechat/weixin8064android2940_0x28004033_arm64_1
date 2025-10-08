package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class qp {
    public qp(kotlin.jvm.internal.i iVar) {
    }

    public final Map a(BaseFinderFeed baseFinderFeed) {
        FinderObject feedObject;
        FinderObject feedObject2;
        jp1 liveInfo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("feed_id", ah0.v.t(baseFinderFeed.getFeedObject().getFeedObject().getId()));
        FinderItem feedObject3 = baseFinderFeed.getFeedObject();
        linkedHashMap.put("live_id", (feedObject3 == null || (feedObject2 = feedObject3.getFeedObject()) == null || (liveInfo = feedObject2.getLiveInfo()) == null) ? "0" : Long.valueOf(liveInfo.getLong(0)));
        FinderItem feedObject4 = baseFinderFeed.getFeedObject();
        linkedHashMap.put("finder_username", (feedObject4 == null || (feedObject = feedObject4.getFeedObject()) == null) ? null : feedObject.getUsername());
        yc2.s1 s1Var = yc2.s1.f434493e;
        linkedHashMap.put("live_enter_status", 1L);
        linkedHashMap.put("share_username", "");
        return linkedHashMap;
    }

    public final void b(View view, BaseFinderFeed item, String eventId) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        fk2.x1.f(fk2.x1.f230685a, view, "living_label", eventId, 26236, a(item), null, 32, null);
    }
}

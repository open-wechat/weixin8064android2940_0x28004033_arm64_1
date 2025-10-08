package ux1;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class i0 {

    /* renamed from: a */
    public final e0 f376744a;

    /* renamed from: b */
    public final HashMap f376745b;

    /* renamed from: c */
    public final h0 f376746c;

    public i0(e0 mParent) {
        kotlin.jvm.internal.o.g(mParent, "mParent");
        this.f376744a = mParent;
        HashMap map = new HashMap();
        this.f376745b = map;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("onLoadEnd", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$TopicResponse;)V"));
        map.put("com/tencent/mm/plugin/finder/feed/model/FinderTopicFeedLoader$FeedLoadCallback", arrayList);
        this.f376746c = new h0(this);
    }
}

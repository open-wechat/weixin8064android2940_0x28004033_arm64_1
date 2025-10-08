package qi2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class a extends BaseFinderFeed {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FinderItem feedObject) {
        super(feedObject);
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return -20;
    }
}

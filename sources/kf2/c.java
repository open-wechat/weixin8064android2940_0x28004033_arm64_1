package kf2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c extends BaseFinderFeed {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String finderAuthorUsername, String memberTitle, FinderItem feedObject, int i16) {
        super(feedObject);
        o.g(finderAuthorUsername, "finderAuthorUsername");
        o.g(memberTitle, "memberTitle");
        o.g(feedObject, "feedObject");
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return -18;
    }
}

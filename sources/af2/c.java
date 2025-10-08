package af2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public class c extends BaseFinderFeed {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FinderItem feedObject) {
        super(feedObject);
        o.g(feedObject, "feedObject");
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return 11001;
    }
}

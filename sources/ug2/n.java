package ug2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import org.json.JSONObject;
import wq4.p22;

/* loaded from: classes9.dex */
public final class n extends BaseFinderFeed {

    /* renamed from: d */
    public final p22 f372864d;

    /* renamed from: e */
    public JSONObject f372865e;

    /* renamed from: f */
    public boolean f372866f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderItem feedObject, p22 container) {
        super(feedObject);
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(container, "container");
        this.f372864d = container;
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return 1;
    }
}

package to2;

import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import wq4.al2;

/* loaded from: classes2.dex */
public final class t implements androidx.lifecycle.f1 {

    /* renamed from: a, reason: collision with root package name */
    public final sf2.l1 f366377a;

    /* renamed from: b, reason: collision with root package name */
    public final al2 f366378b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderTimelineFeedLoader f366379c;

    public t(sf2.l1 item, al2 contextObj, FinderTimelineFeedLoader finderTimelineFeedLoader) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f366377a = item;
        this.f366378b = contextObj;
        this.f366379c = finderTimelineFeedLoader;
    }

    @Override // androidx.lifecycle.f1
    public androidx.lifecycle.c1 a(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        return new s(this.f366377a, null, this.f366378b, this.f366379c, 2, null);
    }
}

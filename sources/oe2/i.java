package oe2;

import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;
import java.util.List;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAtFeedLoader f318964d;

    /* renamed from: e */
    public final /* synthetic */ List f318965e;

    /* renamed from: f */
    public final /* synthetic */ j f318966f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderAtFeedLoader finderAtFeedLoader, List list, j jVar) {
        super(0);
        this.f318964d = finderAtFeedLoader;
        this.f318965e = list;
        this.f318966f = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderAtFeedLoader finderAtFeedLoader = this.f318964d;
        int iOrdinal = finderAtFeedLoader.f113901d.ordinal();
        String str = finderAtFeedLoader.f113902e;
        List list = this.f318965e;
        switch (iOrdinal) {
            case 16:
            case 17:
                break;
            case 18:
                dl2.t.f214868a.m(list, 131072, str, true);
                break;
            default:
                String tag = this.f318966f.getTAG();
                StringBuilder sb6 = new StringBuilder("loaderScene:");
                sb6.append(finderAtFeedLoader.f113901d);
                sb6.append("  list:");
                sb6.append(list.size());
                com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
                dl2.t.f214868a.m(list, 8192, str, true);
                break;
        }
        return oh5.f0.f319900a;
    }
}

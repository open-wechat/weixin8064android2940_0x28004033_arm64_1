package e42;

import com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.x0;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.p0;

/* loaded from: classes2.dex */
public final class l extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public int f218479a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderNativeDramaTimelineFeedLoader f218480b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader) {
        super(finderNativeDramaTimelineFeedLoader, false, 1, null);
        this.f218480b = finderNativeDramaTimelineFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public x0 mergeDataAndNotify(int i16, List list, boolean z16, Object obj) {
        if (this.f218479a != 1) {
            return super.mergeDataAndNotify(i16, list, z16, obj);
        }
        this.f218479a = 0;
        if (list == null) {
            list = p0.f327427d;
        }
        int i17 = FinderNativeDramaTimelineFeedLoader.f99519r;
        FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader = this.f218480b;
        finderNativeDramaTimelineFeedLoader.getClass();
        x0 x0Var = new x0(0, list.size(), new LinkedList(), false, false, 24, null);
        finderNativeDramaTimelineFeedLoader.getDataList().addAll(0, list);
        finderNativeDramaTimelineFeedLoader.getDispatcher().d(0, list.size());
        return x0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        o.g(response, "response");
        this.f218479a = response.getPullType();
        super.mergeRefresh(response, lVar);
    }
}

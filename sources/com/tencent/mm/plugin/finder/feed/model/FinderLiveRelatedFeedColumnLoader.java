package com.tencent.mm.plugin.finder.feed.model;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.live.model.FinderLiveRelatedBaseLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderLiveRelatedFeedColumnLoader;", "Lcom/tencent/mm/plugin/finder/live/model/FinderLiveRelatedBaseLoader;", "com/tencent/mm/plugin/finder/feed/model/h4", "com/tencent/mm/plugin/finder/feed/model/i4", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLiveRelatedFeedColumnLoader extends FinderLiveRelatedBaseLoader {

    /* renamed from: n, reason: collision with root package name */
    public final String f101632n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f101633o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FinderLiveRelatedFeedColumnLoader(Context context, al2 al2Var, String feedVMKey) {
        super(al2Var);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedVMKey, "feedVMKey");
        this.f101632n = feedVMKey;
        this.f101633o = new Object();
        com.tencent.mm.sdk.platformtools.m2.j(getB(), "FinderGlobalVMStore getViewModel init:".concat(feedVMKey), null);
        to2.s sVar = (to2.s) to2.d0.f366182a.a(feedVMKey, to2.s.class, null);
        if (sVar != null) {
            sVar.f366370s.observe((androidx.lifecycle.y) context, new f4(this));
        }
        createDataFetch();
    }

    public final List b(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof sf2.f1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new xd2.m(((sf2.f1) it.next()).getFeedObject().getFeedObject()));
        }
        return arrayList2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        String b16 = getB();
        StringBuilder sb6 = new StringBuilder("FinderGlobalVMStore getViewModel createDataFetch:");
        String str = this.f101632n;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j(b16, sb6.toString(), null);
        return new h4(this, (to2.s) to2.d0.f366182a.a(str, to2.s.class, null));
    }

    @Override // com.tencent.mm.plugin.finder.live.model.FinderLiveRelatedBaseLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        di5.l lVar = this.f105845d;
        if (lVar != null) {
            lVar.invoke(response);
        }
    }
}

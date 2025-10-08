package qk2;

import ah0.v;
import androidx.recyclerview.widget.o1;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.a0;
import com.tencent.mm.plugin.finder.feed.model.internal.w0;
import com.tencent.mm.plugin.finder.feed.model.internal.x0;
import com.tencent.mm.plugin.finder.search.eventsearch.FinderActivitySearchLoader;
import di5.l;
import java.util.AbstractCollection;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class e extends a0 {

    /* renamed from: a */
    public final /* synthetic */ FinderActivitySearchLoader f337762a;

    public e(FinderActivitySearchLoader finderActivitySearchLoader) {
        this.f337762a = finderActivitySearchLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public o1 getListUpdateCallback() {
        return new c();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public x0 mergeDataAndNotify(int i16, List list, boolean z16, Object obj) {
        return new x0(-1, 0, new LinkedList(), false, false, 24, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeInit(IResponse response, l lVar) {
        o.g(response, "response");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeInsert(IResponse response, l lVar) {
        o.g(response, "response");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeInsertSpecifiedLocation(IResponse response, w0 objectId, l lVar) {
        o.g(response, "response");
        o.g(objectId, "objectId");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeLoadMore(IResponse response, l lVar) {
        List incrementList;
        AbstractCollection dataList;
        o.g(response, "response");
        FinderActivitySearchLoader finderActivitySearchLoader = this.f337762a;
        int size = finderActivitySearchLoader.getDataList().size();
        a aVar = response instanceof a ? (a) response : null;
        if (aVar != null && (incrementList = aVar.getIncrementList()) != null && (dataList = finderActivitySearchLoader.getDataList()) != null) {
            dataList.addAll(incrementList);
        }
        l lVar2 = finderActivitySearchLoader.f118240f;
        if (lVar2 != null) {
            lVar2.invoke(Integer.valueOf(size));
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, l lVar) {
        List incrementList;
        AbstractCollection dataList;
        o.g(response, "response");
        FinderActivitySearchLoader finderActivitySearchLoader = this.f337762a;
        int size = finderActivitySearchLoader.getDataList().size();
        a aVar = response instanceof a ? (a) response : null;
        if (aVar != null && (incrementList = aVar.getIncrementList()) != null && (dataList = finderActivitySearchLoader.getDataList()) != null) {
            dataList.addAll(incrementList);
        }
        v.V(new d(finderActivitySearchLoader, size));
    }
}

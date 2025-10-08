package sl2;

import ah0.v;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.b1;
import com.tencent.mm.plugin.finder.feed.model.internal.h;
import com.tencent.mm.plugin.finder.ui.fav.ui.FinderLocalFeedLoader;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import java.util.List;
import kotlin.jvm.internal.o;
import s65.q3;

/* loaded from: classes2.dex */
public final class f extends h {

    /* renamed from: a */
    public final /* synthetic */ FinderLocalFeedLoader f357232a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(FinderLocalFeedLoader finderLocalFeedLoader) {
        super(finderLocalFeedLoader, false, 1, null);
        this.f357232a = finderLocalFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h
    public boolean filterSameFeed() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, l lVar) {
        o.g(response, "response");
        q3 q3Var = new q3(response.getPullType());
        if (response.getErrType() == 0 && response.getErrCode() == 0) {
            q3Var.f352590c = a3.f181960a.getResources().getString(R.string.f8a);
            q3Var.f352589b = 1;
        } else {
            q3Var.f352590c = a3.f181960a.getResources().getString(R.string.f8x);
            q3Var.f352589b = -1;
        }
        List incrementList = response.getIncrementList();
        int size = incrementList != null ? incrementList.size() : 0;
        q3Var.f352594g = size > 0;
        FinderLocalFeedLoader finderLocalFeedLoader = this.f357232a;
        q3Var.f352593f = finderLocalFeedLoader.f121540i;
        m2.j(finderLocalFeedLoader.getF113903f(), "[onFetchRefreshDone] reason=" + q3Var, null);
        v.V(new e(this, new b1(response.getHasMore() ? 12 : (finderLocalFeedLoader.getDataList().size() == 0 || size == 0 || finderLocalFeedLoader.getDataList().size() <= size) ? 6 : 4, response.getIncrementList(), response.getIsNeedClear(), null, 8, null), q3Var, this.f357232a, lVar, response));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public boolean needCleanWhenRefresh(List newList) {
        o.g(newList, "newList");
        return false;
    }
}

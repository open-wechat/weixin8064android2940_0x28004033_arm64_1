package jf2;

import ah0.v;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.b1;
import com.tencent.mm.plugin.finder.member.mine.FinderMemberCardListContract$FinderMemberCardListLoader;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import ph5.n0;
import s65.q3;

/* loaded from: classes2.dex */
public final class e extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a */
    public final /* synthetic */ FinderMemberCardListContract$FinderMemberCardListLoader f279622a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader) {
        super(finderMemberCardListContract$FinderMemberCardListLoader, false, 1, null);
        this.f279622a = finderMemberCardListContract$FinderMemberCardListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        int pullType = response.getPullType();
        q3 q3Var = new q3(pullType);
        if (response.getErrType() == 0 && response.getErrCode() == 0) {
            q3Var.f352590c = a3.f181960a.getResources().getString(R.string.f8a);
            q3Var.f352589b = 1;
        } else {
            q3Var.f352590c = a3.f181960a.getResources().getString(R.string.f8x);
            q3Var.f352589b = -1;
        }
        q3Var.f352594g = response.getPullType() != 0;
        q3Var.f352593f = response.getHasMore();
        int i16 = 4;
        if ((pullType == 0 || pullType == 4) && q3Var.f352595h > 0) {
            q3Var.f352590c = null;
        }
        FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader = this.f279622a;
        m2.j(finderMemberCardListContract$FinderMemberCardListLoader.getF113903f(), "[onFetchRefreshDone]  reason=" + q3Var, null);
        List incrementList = response.getIncrementList();
        int size = incrementList != null ? incrementList.size() : 0;
        if (response.getHasMore()) {
            if (size <= finderMemberCardListContract$FinderMemberCardListLoader.getDataList().size()) {
                i16 = 2;
            }
        } else if (finderMemberCardListContract$FinderMemberCardListLoader.getDataList().size() == 0 || size == 0 || finderMemberCardListContract$FinderMemberCardListLoader.getDataList().size() <= size) {
            List incrementList2 = response.getIncrementList();
            if (incrementList2 != null && incrementList2.isEmpty()) {
                i16 = 7;
            } else {
                List incrementList3 = response.getIncrementList();
                if (incrementList3 != null && incrementList3.containsAll(n0.Q0(finderMemberCardListContract$FinderMemberCardListLoader.getDataList()))) {
                    i16 = 6;
                }
            }
        }
        v.V(new d(this, new b1(i16, response.getIncrementList(), response.getIsNeedClear(), null, 8, null), q3Var, this.f279622a, lVar, response));
    }
}

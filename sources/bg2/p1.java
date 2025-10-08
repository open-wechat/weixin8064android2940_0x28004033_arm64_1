package bg2;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.ph;
import s65.q3;

/* loaded from: classes9.dex */
public final class p1 extends ph {

    /* renamed from: e */
    public final /* synthetic */ q1 f15592e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(q1 q1Var, FinderRefreshLayout finderRefreshLayout) {
        super(finderRefreshLayout);
        this.f15592e = q1Var;
        kotlin.jvm.internal.o.d(finderRefreshLayout);
    }

    @Override // com.tencent.mm.plugin.finder.view.ph, s65.p1
    public void onPreFinishRefresh(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        super.onPreFinishRefresh(reason);
        this.f15592e.f15598f.onRefreshEnd(reason);
    }
}

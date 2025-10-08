package com.tencent.mm.plugin.finder.lottery.history;

import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.feed.model.FinderLiveLotteryListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import qe2.f2;
import qe2.j2;
import s65.a1;
import sf2.z2;
import zd2.v0;

/* loaded from: classes.dex */
public final class n extends BaseFinderLotteryContract.Presenter {

    /* renamed from: h */
    public boolean f113933h;

    /* renamed from: i */
    public final boolean f113934i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderLiveLotteryListLoader loader) {
        super(loader);
        kotlin.jvm.internal.o.g(loader, "loader");
        this.f113933h = true;
        tb2.e eVar = tb2.e.f363001m;
        this.f113934i = eVar != null && ((v0) eVar.a(v0.class)).Q;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract.Presenter
    public WxRecyclerAdapter c() {
        return new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.lottery.history.FinderLotteryListContract$Presenter$generateAdapter$1
            @Override // c75.s
            public r getItemConvert(int type) {
                return type == z2.class.hashCode() ? new j2() : new f2(this.this$0);
            }
        }, this.f115637d.getDataListJustForAdapter(), false);
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract.Presenter
    public void f(BaseFinderLotteryContract.ViewCallback callback) {
        RecyclerView recyclerView;
        kotlin.jvm.internal.o.g(callback, "callback");
        super.f(callback);
        BaseFeedLoader baseFeedLoader = this.f115637d;
        FinderLiveLotteryListLoader finderLiveLotteryListLoader = baseFeedLoader instanceof FinderLiveLotteryListLoader ? (FinderLiveLotteryListLoader) baseFeedLoader : null;
        if (finderLiveLotteryListLoader != null) {
            finderLiveLotteryListLoader.f101630i = new l(this, callback);
        }
        BaseFinderLotteryContract.ViewCallback viewCallback = this.f115639f;
        if (viewCallback == null || (recyclerView = viewCallback.a().getRecyclerView()) == null) {
            return;
        }
        a1.g(recyclerView, new m(this));
    }
}

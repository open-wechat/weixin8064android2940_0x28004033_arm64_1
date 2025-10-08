package com.tencent.mm.plugin.finder.lottery.history;

import android.content.Intent;
import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.feed.model.FinderLiveLotteryHistoryLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import sf2.w2;

/* loaded from: classes.dex */
public final class g extends BaseFinderLotteryContract.Presenter {

    /* renamed from: h */
    public final int f113924h;

    /* renamed from: i */
    public final String f113925i;

    /* renamed from: m */
    public final byte[] f113926m;

    /* renamed from: n */
    public final int f113927n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i16, long j16, long j17, String objectNonceId, String anchorUsername, byte[] bArr, int i17, FinderLiveLotteryHistoryLoader loader) {
        super(loader);
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        kotlin.jvm.internal.o.g(loader, "loader");
        this.f113924h = i16;
        this.f113925i = anchorUsername;
        this.f113926m = bArr;
        this.f113927n = i17;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract.Presenter
    public WxRecyclerAdapter c() {
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.lottery.history.FinderLotteryHistoryContract$Presenter$generateAdapter$1
            @Override // c75.s
            public r getItemConvert(int type) {
                return type == w2.class.hashCode() ? new j() : new i();
            }
        }, this.f115637d.getDataListJustForAdapter(), false);
        wxRecyclerAdapter.f20416o = new e(this);
        return wxRecyclerAdapter;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract.Presenter
    public void f(BaseFinderLotteryContract.ViewCallback callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.f(callback);
        BaseFeedLoader baseFeedLoader = this.f115637d;
        FinderLiveLotteryHistoryLoader finderLiveLotteryHistoryLoader = baseFeedLoader instanceof FinderLiveLotteryHistoryLoader ? (FinderLiveLotteryHistoryLoader) baseFeedLoader : null;
        if (finderLiveLotteryHistoryLoader != null) {
            Intent intent = callback.f115642d.getIntent();
            kotlin.jvm.internal.o.f(intent, "getIntent(...)");
            finderLiveLotteryHistoryLoader.initFromCache(intent);
            finderLiveLotteryHistoryLoader.f101623h = new f(this);
        }
    }
}

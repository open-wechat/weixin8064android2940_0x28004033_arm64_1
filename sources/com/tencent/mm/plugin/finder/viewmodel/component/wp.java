package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class wp extends com.tencent.mm.plugin.finder.feed.a9 {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f128214q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp(FinderImmersiveVideoUIC finderImmersiveVideoUIC, AppCompatActivity appCompatActivity, up upVar, int i16) {
        super((MMActivity) appCompatActivity, upVar, 0, i16, false);
        this.f128214q = finderImmersiveVideoUIC;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
    }

    @Override // com.tencent.mm.plugin.finder.feed.a9, com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void n(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        o();
        p(data);
    }

    @Override // com.tencent.mm.plugin.finder.feed.a9, com.tencent.mm.plugin.finder.feed.r0
    public void s() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public RefreshLoadMoreLayout t() {
        FinderImmersiveVideoUIC finderImmersiveVideoUIC = this.f128214q;
        RefreshLoadMoreLayout refreshLoadMoreLayout = new RefreshLoadMoreLayout(finderImmersiveVideoUIC.getActivity());
        refreshLoadMoreLayout.setRecyclerView(finderImmersiveVideoUIC.D3());
        return refreshLoadMoreLayout;
    }
}

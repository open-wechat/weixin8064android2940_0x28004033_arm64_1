package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class dp extends com.tencent.mm.plugin.finder.feed.a9 {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveImageUIC f126136q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp(FinderImmersiveImageUIC finderImmersiveImageUIC, AppCompatActivity appCompatActivity, bp bpVar, int i16) {
        super((MMActivity) appCompatActivity, bpVar, 0, i16, false);
        this.f126136q = finderImmersiveImageUIC;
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
        FinderImmersiveImageUIC finderImmersiveImageUIC = this.f126136q;
        RefreshLoadMoreLayout refreshLoadMoreLayout = new RefreshLoadMoreLayout(finderImmersiveImageUIC.getActivity());
        refreshLoadMoreLayout.setRecyclerView(finderImmersiveImageUIC.D3());
        return refreshLoadMoreLayout;
    }
}

package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q extends mi {

    /* renamed from: r */
    public final boolean f102915r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(MMActivity context, p presenter, int i16, int i17, boolean z16) {
        super(context, presenter, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f102915r = z16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void p(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.p(data);
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = l();
        View viewInflate = com.tencent.mm.ui.ad.b(this.f103030d).inflate(R.layout.bs8, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayoutL.setLoadMoreFooter(viewInflate);
    }

    @Override // com.tencent.mm.plugin.finder.feed.mi, com.tencent.mm.plugin.finder.feed.r0
    public void s() {
        l0 l0Var = this.f103031e;
        kotlin.jvm.internal.o.e(l0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderLoaderFeedUIContract.Presenter");
        ((ji) l0Var).m0();
        if (this.f102915r) {
            kotlin.jvm.internal.o.e(l0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderLoaderFeedUIContract.Presenter");
            ((ji) l0Var).k0();
        }
    }
}

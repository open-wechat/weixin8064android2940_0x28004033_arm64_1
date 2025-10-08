package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes10.dex */
public final class kc extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ TextStatusLikeListFragment f164122a;

    public kc(TextStatusLikeListFragment textStatusLikeListFragment) {
        this.f164122a = textStatusLikeListFragment;
    }

    @Override // s65.o3
    public void b(int i16) {
        ah0.v.V(new jc(this.f164122a));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        TextStatusLikeListFragment textStatusLikeListFragment = this.f164122a;
        vb vbVar = textStatusLikeListFragment.f163711r;
        if (vbVar == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        if (vbVar.a()) {
            return;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = textStatusLikeListFragment.f163707n;
        if (refreshLoadMoreLayout != null) {
            RefreshLoadMoreLayout.I(refreshLoadMoreLayout, null, 1, null);
        } else {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
    }
}

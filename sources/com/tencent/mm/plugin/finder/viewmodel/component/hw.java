package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class hw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mw f126593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(mw mwVar) {
        super(0);
        this.f126593d = mwVar;
    }

    @Override // di5.a
    public Object invoke() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) this.f126593d.getRootView().findViewById(R.id.m6e);
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout.getRecyclerView();
        }
        return null;
    }
}

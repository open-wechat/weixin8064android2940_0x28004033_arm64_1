package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ri implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSnsHeaderView f124933d;

    public ri(int i16, FinderSnsHeaderView finderSnsHeaderView, int i17) {
        this.f124933d = finderSnsHeaderView;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        FinderSnsHeaderView finderSnsHeaderView = this.f124933d;
        g4Var.d(1, finderSnsHeaderView.getContext().getResources().getColor(R.color.f35373ac), finderSnsHeaderView.getContext().getString(R.string.f46324sl));
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_SNS_LIVE_LIST_SETTING_ENABLE_INT_SYNC, 0);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        if (((Integer) objM).intValue() == 1) {
            g4Var.a(2, R.string.f5k);
        }
    }
}

package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class d6 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFansClubAnchorContactSettingView f109865a;

    public d6(FinderLiveFansClubAnchorContactSettingView finderLiveFansClubAnchorContactSettingView) {
        this.f109865a = finderLiveFansClubAnchorContactSettingView;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        n82.b viewScope;
        int i16 = FinderLiveFansClubAnchorContactSettingView.f109504f;
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        FinderLiveFansClubAnchorContactSettingView finderLiveFansClubAnchorContactSettingView = this.f109865a;
        h0Var.f292782d = com.tencent.mm.ui.widget.dialog.r3.g(finderLiveFansClubAnchorContactSettingView.getContext(), finderLiveFansClubAnchorContactSettingView.getContext().getString(R.string.ggd), true, 3, null);
        k0 k0Var = qb2.nc.f334687d;
        if (k0Var == null || (viewScope = k0Var.getViewScope()) == null) {
            return;
        }
        kotlinx.coroutines.l.d(viewScope, null, null, new f6(finderLiveFansClubAnchorContactSettingView, z16, c0Var, h0Var, null), 3, null);
    }
}

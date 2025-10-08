package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class rg implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSettingProtectUI f122050d;

    public rg(FinderSettingProtectUI finderSettingProtectUI) {
        this.f122050d = finderSettingProtectUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        FinderSettingProtectUI finderSettingProtectUI = this.f122050d;
        g4Var.i(1, finderSettingProtectUI.getString(R.string.nqv), finderSettingProtectUI.getResources().getColor(R.color.a2y, null), 0, 0);
    }
}

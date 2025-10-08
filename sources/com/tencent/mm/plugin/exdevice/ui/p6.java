package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class p6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankInfoUI f94076d;

    public p6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94076d = exdeviceRankInfoUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        int iB = com.tencent.mm.sdk.platformtools.m2.g() == 0 ? 2 : ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("WeRunLaunchGroupRankWeAppSwitch", 0);
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94076d;
        if (iB == 2) {
            g4Var.g(3, exdeviceRankInfoUI.getString(R.string.f47093c45), R.raw.bottomsheet_icon_transmit);
        }
        g4Var.g(0, exdeviceRankInfoUI.getString(R.string.f47092c44), R.raw.bottomsheet_icon_transmit);
        g4Var.g(1, exdeviceRankInfoUI.getString(R.string.c46), R.raw.bottomsheet_icon_moment);
        g4Var.g(2, exdeviceRankInfoUI.getString(R.string.f47091c43), R.raw.bottomsheet_icon_donate);
    }
}

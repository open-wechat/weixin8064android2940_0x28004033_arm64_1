package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class k6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankInfoUI f94002d;

    public k6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94002d = exdeviceRankInfoUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94002d;
        if (exdeviceRankInfoUI.Q) {
            g4Var.f(1, exdeviceRankInfoUI.getString(R.string.c4a));
        } else {
            g4Var.f(0, exdeviceRankInfoUI.getString(R.string.c4d));
        }
    }
}

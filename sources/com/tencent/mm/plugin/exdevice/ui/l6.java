package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class l6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankInfoUI f94012d;

    public l6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94012d = exdeviceRankInfoUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94012d;
        if (exdeviceRankInfoUI.f93807z != null && i16 == 0) {
            exdeviceRankInfoUI.Q = true;
            m14.g.a(10);
            uv1.c cVarKa = com.tencent.mm.plugin.exdevice.model.l3.Ka();
            String str = exdeviceRankInfoUI.f93805x;
            String str2 = exdeviceRankInfoUI.f93807z.field_username;
            cVarKa.getClass();
            rg0.j1.n().f345592b.g(new tv1.o(str2, str, 3, ""));
        }
    }
}

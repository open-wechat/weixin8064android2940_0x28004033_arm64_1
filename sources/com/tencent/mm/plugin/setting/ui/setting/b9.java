package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class b9 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f151416d;

    public b9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f151416d = settingsCareModeIntro;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        SettingsCareModeIntro settingsCareModeIntro = this.f151416d;
        if (itemId == settingsCareModeIntro.D) {
            ((h90.t0) ((i90.q0) bv4.n0.c(i90.q0.class))).da(true);
            ((h90.t0) ((i90.q0) bv4.n0.c(i90.q0.class))).ya();
            js4.d.l(false);
            SettingsCareModeIntro.L6(settingsCareModeIntro);
            if (js4.d.e() || js4.d.f() || js4.d.c()) {
                return;
            }
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsCareModeIntro.getContext());
            r1Var.g(settingsCareModeIntro.getContext().getResources().getString(R.string.f48772ij4));
            r1Var.m(R.string.f46425vi);
            r1Var.a(true);
            r1Var.l(new a9(this));
            r1Var.o();
        }
    }
}

package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class k9 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o9 f151736d;

    public k9(o9 o9Var) {
        this.f151736d = o9Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        o9 o9Var = this.f151736d;
        SettingsCareModeIntro settingsCareModeIntro = o9Var.f151871d;
        if (itemId == settingsCareModeIntro.C) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsCareModeIntro.getContext());
            r1Var.g(o9Var.f151871d.getContext().getResources().getString(R.string.f48772ij4));
            r1Var.a(true);
            r1Var.b(new j9(this));
            r1Var.o();
        }
    }
}

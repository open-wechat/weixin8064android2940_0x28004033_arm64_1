package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class rh implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsModifyEmailAddrUI f151980d;

    public rh(SettingsModifyEmailAddrUI settingsModifyEmailAddrUI) {
        this.f151980d = settingsModifyEmailAddrUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsModifyEmailAddrUI settingsModifyEmailAddrUI = this.f151980d;
        settingsModifyEmailAddrUI.f151144h = settingsModifyEmailAddrUI.f151142f.getText().toString().trim();
        if (!com.tencent.mm.sdk.platformtools.x8.Y0(settingsModifyEmailAddrUI.f151144h)) {
            tw4.e1.i(settingsModifyEmailAddrUI.getContext(), R.string.f49173k64, R.string.f46545yv);
            return true;
        }
        Integer num = (Integer) rg0.j1.u().d().l(7, null);
        Boolean boolValueOf = Boolean.valueOf((num == null || (num.intValue() & 2) == 0) ? false : true);
        if (settingsModifyEmailAddrUI.f151144h.equals(settingsModifyEmailAddrUI.f151143g) && boolValueOf.booleanValue()) {
            settingsModifyEmailAddrUI.finish();
        } else {
            vz0.a0 a0Var = new vz0.a0(1, settingsModifyEmailAddrUI.f151144h);
            rg0.j1.d().g(a0Var);
            SettingsModifyEmailAddrUI settingsModifyEmailAddrUI2 = this.f151980d;
            settingsModifyEmailAddrUI2.f151141e = tw4.e1.P(settingsModifyEmailAddrUI2, settingsModifyEmailAddrUI2.getString(R.string.f46545yv), settingsModifyEmailAddrUI.getString(R.string.ipz), true, true, new qh(this, a0Var));
            settingsModifyEmailAddrUI.hideVKB();
        }
        return true;
    }
}

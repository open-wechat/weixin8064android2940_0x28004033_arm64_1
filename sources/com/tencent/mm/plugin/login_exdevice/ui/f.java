package com.tencent.mm.plugin.login_exdevice.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.app.n7;

/* loaded from: classes10.dex */
public class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginAsExDeviceUI f136329d;

    public f(LoginAsExDeviceUI loginAsExDeviceUI) {
        this.f136329d = loginAsExDeviceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = LoginAsExDeviceUI.f136304z;
        LoginAsExDeviceUI loginAsExDeviceUI = this.f136329d;
        loginAsExDeviceUI.getClass();
        n7.b(-1);
        loginAsExDeviceUI.finish();
        loginAsExDeviceUI.overridePendingTransition(R.anim.p, R.anim.co);
        return true;
    }
}

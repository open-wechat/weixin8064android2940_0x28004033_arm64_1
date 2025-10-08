package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class vh implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyNameUI f152120d;

    public vh(SettingsModifyNameUI settingsModifyNameUI) {
        this.f152120d = settingsModifyNameUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsModifyNameUI settingsModifyNameUI = this.f152120d;
        String string = settingsModifyNameUI.f151151e.getText().toString();
        String strF = ho.c.f();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strF)) {
            if (string.matches(".*[" + strF + "].*")) {
                tw4.e1.r(settingsModifyNameUI.getContext(), settingsModifyNameUI.getString(R.string.g1m, strF), settingsModifyNameUI.getString(R.string.yv));
                return false;
            }
        }
        a45.f fVarB = a45.f.b(settingsModifyNameUI.f151151e);
        fVarB.f1004f = 1;
        fVarB.f1003e = 32;
        fVarB.d(settingsModifyNameUI);
        return true;
    }
}

package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class i7 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ String f151658d;

    /* renamed from: e */
    public final /* synthetic */ k7 f151659e;

    public i7(k7 k7Var, String str) {
        this.f151659e = k7Var;
        this.f151658d = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.b0.e(this.f151658d);
            SettingsAliasUI settingsAliasUI = this.f151659e.f151734d;
            tw4.e1.V(settingsAliasUI, settingsAliasUI.getString(R.string.st));
        }
    }
}

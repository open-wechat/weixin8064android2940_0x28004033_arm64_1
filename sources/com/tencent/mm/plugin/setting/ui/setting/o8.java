package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class o8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAuthUI f151870d;

    public o8(SettingsAuthUI settingsAuthUI) {
        this.f151870d = settingsAuthUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        SettingsAuthUI settingsAuthUI = this.f151870d;
        Intent intent = new Intent(settingsAuthUI, (Class<?>) SettingsSearchAuthUI.class);
        SettingsAuthUI settingsAuthUI2 = this.f151870d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(settingsAuthUI2, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$updateOptionMenu$1", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsAuthUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(settingsAuthUI2, "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$updateOptionMenu$1", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.g(settingsAuthUI);
        return true;
    }
}

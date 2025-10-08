package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.setting.ui.setting.permission.SettingMicrophonePermissionUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class cm implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSystemPermissionUI f151460d;

    public cm(SettingsSystemPermissionUI settingsSystemPermissionUI) {
        this.f151460d = settingsSystemPermissionUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsSystemPermissionUI settingsSystemPermissionUI = this.f151460d;
        Intent intent = new Intent(this.f151460d.getContext(), (Class<?>) SettingMicrophonePermissionUI.class);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(settingsSystemPermissionUI, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$initView$8", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsSystemPermissionUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(settingsSystemPermissionUI, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$initView$8", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

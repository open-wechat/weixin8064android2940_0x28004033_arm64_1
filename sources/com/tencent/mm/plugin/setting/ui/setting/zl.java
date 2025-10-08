package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.setting.ui.setting.permission.SettingStoragePermissionUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class zl implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSystemPermissionUI f152277d;

    public zl(SettingsSystemPermissionUI settingsSystemPermissionUI) {
        this.f152277d = settingsSystemPermissionUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsSystemPermissionUI settingsSystemPermissionUI = this.f152277d;
        Intent intent = new Intent(this.f152277d.getContext(), (Class<?>) SettingStoragePermissionUI.class);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(settingsSystemPermissionUI, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$initView$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsSystemPermissionUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(settingsSystemPermissionUI, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$initView$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

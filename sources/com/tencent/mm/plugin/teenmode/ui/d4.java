package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class d4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMain f163069d;

    public d4(SettingsTeenModeMain settingsTeenModeMain) {
        this.f163069d = settingsTeenModeMain;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent(this.f163069d, (Class<?>) SettingsTeenModeMainOther.class);
        intent.putExtra("biz_type", 6);
        SettingsTeenModeMain settingsTeenModeMain = this.f163069d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(settingsTeenModeMain, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$22", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsTeenModeMain.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(settingsTeenModeMain, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$22", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

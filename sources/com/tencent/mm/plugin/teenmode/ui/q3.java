package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMain f163208d;

    public q3(SettingsTeenModeMain settingsTeenModeMain) {
        this.f163208d = settingsTeenModeMain;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zX = nt0.b2.X();
        SettingsTeenModeMain settingsTeenModeMain = this.f163208d;
        if (zX) {
            Intent intent = new Intent(settingsTeenModeMain, (Class<?>) SettingsTeenModeMainOther.class);
            intent.putExtra("biz_type", 13);
            SettingsTeenModeMain settingsTeenModeMain2 = this.f163208d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(settingsTeenModeMain2, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$10", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsTeenModeMain2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(settingsTeenModeMain2, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$10", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            Intent intent2 = new Intent(settingsTeenModeMain, (Class<?>) SettingsTeenModeMainFinder.class);
            SettingsTeenModeMain settingsTeenModeMain3 = this.f163208d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent2);
            Collections.reverse(arrayList3);
            ie0.a.d(settingsTeenModeMain3, arrayList3.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$10", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsTeenModeMain3.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(settingsTeenModeMain3, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$10", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

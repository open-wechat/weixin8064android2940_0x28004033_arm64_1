package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class e4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMain f163079d;

    public e4(SettingsTeenModeMain settingsTeenModeMain) {
        this.f163079d = settingsTeenModeMain;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SettingsTeenModeMain.H;
        SettingsTeenModeMain settingsTeenModeMain = this.f163079d;
        settingsTeenModeMain.getClass();
        if (((l44.a0) bv4.n0.c(l44.a0.class)).Aa()) {
            Intent intent = new Intent(settingsTeenModeMain, (Class<?>) SettingsTeenModeMainEmoticon.class);
            SettingsTeenModeMain settingsTeenModeMain2 = this.f163079d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(settingsTeenModeMain2, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$23", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsTeenModeMain2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(settingsTeenModeMain2, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$23", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent2 = new Intent(settingsTeenModeMain, (Class<?>) SettingsTeenModeMainOther.class);
        intent2.putExtra("biz_type", 10);
        SettingsTeenModeMain settingsTeenModeMain3 = this.f163079d;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent2);
        Collections.reverse(arrayList3);
        ie0.a.d(settingsTeenModeMain3, arrayList3.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$23", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsTeenModeMain3.startActivity((Intent) arrayList3.get(0));
        ie0.a.f(settingsTeenModeMain3, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$23", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

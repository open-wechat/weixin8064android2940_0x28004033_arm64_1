package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSysTeenModeIntro f163126d;

    public i3(SettingsSysTeenModeIntro settingsSysTeenModeIntro) {
        this.f163126d = settingsSysTeenModeIntro;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SettingsSysTeenModeIntro.f162932t;
        SettingsSysTeenModeIntro settingsSysTeenModeIntro = this.f163126d;
        settingsSysTeenModeIntro.getClass();
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.putExtra("preferred_tab", 0);
        oq4.l.u(settingsSysTeenModeIntro, "com.tencent.mm.ui.LauncherUI", intent, null);
        settingsSysTeenModeIntro.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

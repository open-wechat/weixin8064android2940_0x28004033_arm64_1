package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSysTeenModeIntro f163089d;

    public f3(SettingsSysTeenModeIntro settingsSysTeenModeIntro) {
        this.f163089d = settingsSysTeenModeIntro;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro$initAgeChangeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f163089d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro$initAgeChangeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

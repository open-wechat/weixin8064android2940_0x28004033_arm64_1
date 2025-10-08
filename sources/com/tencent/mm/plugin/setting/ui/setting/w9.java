package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class w9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f152154d;

    public w9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f152154d = settingsCareModeIntro;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        SettingsCareModeIntro settingsCareModeIntro = this.f152154d;
        intent.setClass(settingsCareModeIntro, SettingsHearingAidInitUI.class);
        settingsCareModeIntro.startActivityForResult(intent, settingsCareModeIntro.f150966y.hashCode());
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class l5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTeenModeMainMiniProgram f163161d;

    public l5(SettingsTeenModeMainMiniProgram settingsTeenModeMainMiniProgram) {
        this.f163161d = settingsTeenModeMainMiniProgram;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainMiniProgram$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsTeenModeMainMiniProgram settingsTeenModeMainMiniProgram = this.f163161d;
        settingsTeenModeMainMiniProgram.f162990i = 2;
        settingsTeenModeMainMiniProgram.K6();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainMiniProgram$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

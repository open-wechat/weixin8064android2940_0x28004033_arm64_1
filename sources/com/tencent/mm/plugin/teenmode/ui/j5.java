package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class j5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMainMiniProgram f163136d;

    public j5(SettingsTeenModeMainMiniProgram settingsTeenModeMainMiniProgram) {
        this.f163136d = settingsTeenModeMainMiniProgram;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainMiniProgram$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsTeenModeMainMiniProgram settingsTeenModeMainMiniProgram = this.f163136d;
        settingsTeenModeMainMiniProgram.f162990i = 1;
        settingsTeenModeMainMiniProgram.K6();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainMiniProgram$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

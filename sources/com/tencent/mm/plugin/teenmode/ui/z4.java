package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class z4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMainEmoticon f163297d;

    public z4(SettingsTeenModeMainEmoticon settingsTeenModeMainEmoticon) {
        this.f163297d = settingsTeenModeMainEmoticon;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainEmoticon$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsTeenModeMainEmoticon settingsTeenModeMainEmoticon = this.f163297d;
        settingsTeenModeMainEmoticon.f162981g = 0;
        settingsTeenModeMainEmoticon.K6();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainEmoticon$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

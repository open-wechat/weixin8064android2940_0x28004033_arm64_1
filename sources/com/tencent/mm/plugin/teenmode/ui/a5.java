package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMainEmoticon f163027d;

    public a5(SettingsTeenModeMainEmoticon settingsTeenModeMainEmoticon) {
        this.f163027d = settingsTeenModeMainEmoticon;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainEmoticon$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsTeenModeMainEmoticon settingsTeenModeMainEmoticon = this.f163027d;
        settingsTeenModeMainEmoticon.f162981g = 2;
        settingsTeenModeMainEmoticon.K6();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainEmoticon$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

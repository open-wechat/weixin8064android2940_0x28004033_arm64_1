package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* renamed from: com.tencent.mm.plugin.setting.ui.setting.do, reason: invalid class name */
/* loaded from: classes9.dex */
public class Cdo implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151507d;

    public Cdo(SettingsUI settingsUI) {
        this.f151507d = settingsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f151507d.onSetToTop();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

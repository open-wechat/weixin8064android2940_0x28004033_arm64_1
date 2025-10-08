package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class k8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAuthUI f151735d;

    public k8(SettingsAuthUI settingsAuthUI) {
        this.f151735d = settingsAuthUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SettingsAuthUI.f150931y;
        SettingsAuthUI settingsAuthUI = this.f151735d;
        settingsAuthUI.P6(false);
        settingsAuthUI.Q6(true);
        AppCompatActivity context = settingsAuthUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((o7) d05.z.f207384a.a(context).a(o7.class)).B3(null);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

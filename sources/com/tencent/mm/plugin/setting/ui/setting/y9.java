package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsCareModeIntro f152232d;

    public y9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f152232d = settingsCareModeIntro;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsCareModeIntro settingsCareModeIntro = this.f152232d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsCareModeIntro.getContext());
        r1Var.g(settingsCareModeIntro.getContext().getResources().getString(R.string.ij4));
        r1Var.a(true);
        r1Var.b(new x9(this));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

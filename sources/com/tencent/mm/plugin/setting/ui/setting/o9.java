package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class o9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsCareModeIntro f151871d;

    public o9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f151871d = settingsCareModeIntro;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsCareModeIntro settingsCareModeIntro = this.f151871d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) settingsCareModeIntro.getContext(), 1, true);
        i1Var.f198461i = new i9(this);
        i1Var.f198469q = new k9(this);
        i1Var.q(settingsCareModeIntro.getResources().getString(R.string.lsi), 17, 0);
        i1Var.f198466p = new l9(this);
        i1Var.A = new m9(this);
        i1Var.f198453d = new n9(this);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsCareModeIntro$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

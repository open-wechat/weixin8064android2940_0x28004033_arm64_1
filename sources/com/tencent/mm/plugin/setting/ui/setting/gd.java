package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class gd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidInitUI f151610d;

    public gd(SettingsHearingAidInitUI settingsHearingAidInitUI) {
        this.f151610d = settingsHearingAidInitUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidInitUI settingsHearingAidInitUI = this.f151610d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsHearingAidInitUI.getContext());
        r1Var.a(false);
        r1Var.g(settingsHearingAidInitUI.getString(R.string.nwg));
        r1Var.n(settingsHearingAidInitUI.getString(R.string.nwf));
        r1Var.j(settingsHearingAidInitUI.getString(R.string.nwe));
        r1Var.b(new fd(settingsHearingAidInitUI));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

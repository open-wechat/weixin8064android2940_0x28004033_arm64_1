package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ad implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidFinishUI f151384d;

    public ad(SettingsHearingAidFinishUI settingsHearingAidFinishUI) {
        this.f151384d = settingsHearingAidFinishUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidFinishUI settingsHearingAidFinishUI = this.f151384d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsHearingAidFinishUI.getContext());
        r1Var.g(settingsHearingAidFinishUI.getString(R.string.nw_));
        r1Var.n(settingsHearingAidFinishUI.getString(R.string.nwb));
        r1Var.j(settingsHearingAidFinishUI.getString(R.string.nwa));
        r1Var.b(new zc(settingsHearingAidFinishUI));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

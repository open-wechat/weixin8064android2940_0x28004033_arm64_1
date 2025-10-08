package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class vd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestUI f152117d;

    public vd(SettingsHearingAidTestUI settingsHearingAidTestUI) {
        this.f152117d = settingsHearingAidTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$initAudioTestMode$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidTestUI settingsHearingAidTestUI = this.f152117d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsHearingAidTestUI.getContext());
        r1Var.a(false);
        r1Var.g(settingsHearingAidTestUI.getString(R.string.nx5));
        r1Var.n(settingsHearingAidTestUI.getString(R.string.nx3));
        r1Var.j(settingsHearingAidTestUI.getString(R.string.nx4));
        r1Var.b(new ud(settingsHearingAidTestUI));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$initAudioTestMode$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

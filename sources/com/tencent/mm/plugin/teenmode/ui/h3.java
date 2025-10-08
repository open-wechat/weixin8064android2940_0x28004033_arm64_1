package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class h3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSysTeenModeIntro f163117d;

    public h3(SettingsSysTeenModeIntro settingsSysTeenModeIntro) {
        this.f163117d = settingsSysTeenModeIntro;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SettingsSysTeenModeIntro.f162932t;
        SettingsSysTeenModeIntro settingsSysTeenModeIntro = this.f163117d;
        new m44.c1().j().s(new e3(tw4.e1.P(settingsSysTeenModeIntro.getContext(), "", settingsSysTeenModeIntro.getContext().getString(R.string.ggd), true, false, null), settingsSysTeenModeIntro));
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsSysTeenModeIntro$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

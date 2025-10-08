package com.tencent.mm.plugin.setting.ui.setting;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.nd4;

/* loaded from: classes6.dex */
public class yh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyPatSuffixUI f152239d;

    public yh(SettingsModifyPatSuffixUI settingsModifyPatSuffixUI) {
        this.f152239d = settingsModifyPatSuffixUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsModifyPatSuffixUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsModifyPatSuffixUI settingsModifyPatSuffixUI = this.f152239d;
        settingsModifyPatSuffixUI.hideVKB();
        Editable text = settingsModifyPatSuffixUI.f151157g.getText();
        settingsModifyPatSuffixUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsModifyPatSuffixUI", "doModifyPatSuffixScene %s", text);
        nd4 nd4Var = new nd4();
        nd4Var.f405597d = com.tencent.mm.sdk.platformtools.x8.o(text.toString()).trim();
        ((lv0.f) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Fa()).b(new s53.h0(222, nd4Var));
        settingsModifyPatSuffixUI.f151160m = tw4.e1.P(settingsModifyPatSuffixUI.getContext(), "", settingsModifyPatSuffixUI.getString(R.string.gy7), false, false, null);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyPatSuffixUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

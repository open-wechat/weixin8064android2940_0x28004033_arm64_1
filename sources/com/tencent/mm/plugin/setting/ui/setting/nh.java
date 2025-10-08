package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class nh implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsModifyEmailAddrUI f151851d;

    public nh(SettingsModifyEmailAddrUI settingsModifyEmailAddrUI) {
        this.f151851d = settingsModifyEmailAddrUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsModifyEmailAddrUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rz0.q1 q1Var = new rz0.q1((String) rg0.j1.u().d().l(2, null));
        rg0.j1.d().g(q1Var);
        SettingsModifyEmailAddrUI settingsModifyEmailAddrUI = this.f151851d;
        settingsModifyEmailAddrUI.f151141e = tw4.e1.P(settingsModifyEmailAddrUI.getContext(), settingsModifyEmailAddrUI.getString(R.string.f46545yv), settingsModifyEmailAddrUI.getString(R.string.iqd), true, true, new mh(this, q1Var));
        settingsModifyEmailAddrUI.hideVKB();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyEmailAddrUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class kh implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsModifyEmailAddrUI f151745d;

    public kh(SettingsModifyEmailAddrUI settingsModifyEmailAddrUI) {
        this.f151745d = settingsModifyEmailAddrUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsModifyEmailAddrUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rg0.j1.d().g(new rz0.e1(4));
        SettingsModifyEmailAddrUI settingsModifyEmailAddrUI = this.f151745d;
        String string = settingsModifyEmailAddrUI.getString(R.string.f46545yv);
        SettingsModifyEmailAddrUI settingsModifyEmailAddrUI2 = this.f151745d;
        settingsModifyEmailAddrUI.f151141e = tw4.e1.P(settingsModifyEmailAddrUI, string, settingsModifyEmailAddrUI2.getString(R.string.j0h), true, true, new jh(this));
        settingsModifyEmailAddrUI2.hideVKB();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyEmailAddrUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

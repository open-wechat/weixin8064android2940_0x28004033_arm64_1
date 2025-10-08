package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class nm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTrustFriendUI f151856d;

    public nm(SettingsTrustFriendUI settingsTrustFriendUI) {
        this.f151856d = settingsTrustFriendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsTrustFriendUI settingsTrustFriendUI = this.f151856d;
        if (settingsTrustFriendUI.f151327m) {
            settingsTrustFriendUI.f151327m = false;
            settingsTrustFriendUI.f151324g.notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

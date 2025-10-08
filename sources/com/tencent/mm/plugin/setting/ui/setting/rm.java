package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class rm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTrustFriendUI f151987d;

    public rm(SettingsTrustFriendUI settingsTrustFriendUI) {
        this.f151987d = settingsTrustFriendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fys) + "/security/readtemplate?t=w_security_center_website/trusted_friend_guide");
        oq4.l.j(this.f151987d, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

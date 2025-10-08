package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAboutMicroMsgUI f151480d;

    public d6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI) {
        this.f151480d = settingsAboutMicroMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMicroMsgUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/L2gYohyNu0eD41ud");
        oq4.l.j(this.f151480d.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMicroMsgUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

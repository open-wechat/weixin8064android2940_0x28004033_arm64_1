package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.net.Uri;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class a6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAboutMicroMsgUI f151377d;

    public a6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI) {
        this.f151377d = settingsAboutMicroMsgUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        SettingsAboutMicroMsgUI settingsAboutMicroMsgUI = this.f151377d;
        if (itemId == 0) {
            com.tencent.mm.sdk.platformtools.b0.e(settingsAboutMicroMsgUI.getString(R.string.f48129fz0));
            tw4.u7.i(settingsAboutMicroMsgUI, settingsAboutMicroMsgUI.getString(R.string.iow), R.drawable.icon_toast_ok);
            ql3.f.INSTANCE.idkeyStat(250L, 32L, 1L, false);
            return;
        }
        if (itemId != 1) {
            return;
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setFlags(268435456);
        intent.setData(Uri.parse("tel:" + settingsAboutMicroMsgUI.getString(R.string.f48129fz0)));
        SettingsAboutMicroMsgUI settingsAboutMicroMsgUI2 = this.f151377d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(settingsAboutMicroMsgUI2, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMicroMsgUI$15", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsAboutMicroMsgUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(settingsAboutMicroMsgUI2, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutMicroMsgUI$15", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ql3.f.INSTANCE.idkeyStat(250L, 31L, 1L, false);
    }
}

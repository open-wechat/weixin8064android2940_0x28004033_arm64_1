package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI;

/* loaded from: classes6.dex */
public class sh implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsModifyEmailAddrUI f152012d;

    public sh(SettingsModifyEmailAddrUI settingsModifyEmailAddrUI) {
        this.f152012d = settingsModifyEmailAddrUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
        SettingsModifyEmailAddrUI settingsModifyEmailAddrUI = this.f152012d;
        Intent intent = new Intent(settingsModifyEmailAddrUI, (Class<?>) RegByMobileSetPwdUI.class);
        String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
        if (ga5.a.f236988a.a()) {
            intent.putExtra("kintent_hint", settingsModifyEmailAddrUI.getString(R.string.j0c));
        } else {
            intent.putExtra("kintent_hint", settingsModifyEmailAddrUI.getString(R.string.j0d));
        }
        intent.putExtra("from_unbind", true);
        settingsModifyEmailAddrUI.startActivityForResult(intent, 1);
    }
}

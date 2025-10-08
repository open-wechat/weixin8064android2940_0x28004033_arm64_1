package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class jm implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTrustFriendUI f151716d;

    public jm(SettingsTrustFriendUI settingsTrustFriendUI) {
        this.f151716d = settingsTrustFriendUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SettingsTrustFriendUI.K6(this.f151716d);
    }
}

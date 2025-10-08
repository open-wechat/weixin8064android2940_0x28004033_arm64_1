package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class km implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTrustFriendUI f151752d;

    public km(SettingsTrustFriendUI settingsTrustFriendUI) {
        this.f151752d = settingsTrustFriendUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f151752d.finish();
    }
}

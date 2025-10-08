package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class im implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lp3.v f151674d;

    public im(SettingsTrustFriendUI settingsTrustFriendUI, lp3.v vVar) {
        this.f151674d = vVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151674d);
    }
}

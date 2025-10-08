package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class mm implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ lp3.b0 f151828d;

    public mm(SettingsTrustFriendUI settingsTrustFriendUI, lp3.b0 b0Var) {
        this.f151828d = b0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151828d);
    }
}

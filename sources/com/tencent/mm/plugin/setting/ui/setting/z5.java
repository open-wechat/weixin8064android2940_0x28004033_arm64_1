package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class z5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAboutMicroMsgUI f152254d;

    public z5(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI) {
        this.f152254d = settingsAboutMicroMsgUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        SettingsAboutMicroMsgUI settingsAboutMicroMsgUI = this.f152254d;
        if (settingsAboutMicroMsgUI.f150885v) {
            g4Var.f(0, settingsAboutMicroMsgUI.getString(R.string.iov));
        }
        if (settingsAboutMicroMsgUI.f150886w) {
            g4Var.f(1, settingsAboutMicroMsgUI.getString(R.string.iou));
        }
    }
}

package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;

/* loaded from: classes.dex */
public class t3 implements mq4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsTeenModeMain f163237a;

    public t3(SettingsTeenModeMain settingsTeenModeMain) {
        this.f163237a = settingsTeenModeMain;
    }

    @Override // mq4.i
    public void onKindaBusinessCallback(Intent intent) {
        if (intent.getStringExtra("event").equals("teenagerPayDetailUIPage_Back")) {
            int i16 = SettingsTeenModeMain.H;
            this.f163237a.M6();
        }
    }
}

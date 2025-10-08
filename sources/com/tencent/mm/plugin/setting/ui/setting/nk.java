package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;

/* loaded from: classes4.dex */
public class nk implements q35.v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSearchAuthUI f151854d;

    public nk(SettingsSearchAuthUI settingsSearchAuthUI) {
        this.f151854d = settingsSearchAuthUI;
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "click search back", null);
        this.f151854d.finish();
    }
}

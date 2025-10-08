package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class mf implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CheckBoxPreference f151815d;

    /* renamed from: e */
    public final /* synthetic */ boolean f151816e;

    /* renamed from: f */
    public final /* synthetic */ boolean f151817f;

    /* renamed from: g */
    public final /* synthetic */ SettingsManageFindMoreUI f151818g;

    public mf(SettingsManageFindMoreUI settingsManageFindMoreUI, CheckBoxPreference checkBoxPreference, boolean z16, boolean z17) {
        this.f151818g = settingsManageFindMoreUI;
        this.f151815d = checkBoxPreference;
        this.f151816e = z16;
        this.f151817f = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        CheckBoxPreference checkBoxPreference = this.f151815d;
        if (checkBoxPreference != null) {
            checkBoxPreference.W(false);
        }
        if (this.f151816e) {
            return;
        }
        this.f151818g.V6(this.f151817f, 2097152L, 50);
    }
}

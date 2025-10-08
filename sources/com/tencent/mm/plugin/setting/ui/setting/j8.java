package com.tencent.mm.plugin.setting.ui.setting;

import android.view.ViewTreeObserver;

/* loaded from: classes4.dex */
public final class j8 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAuthUI f151699d;

    public j8(SettingsAuthUI settingsAuthUI) {
        this.f151699d = settingsAuthUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i16 = SettingsAuthUI.f150931y;
        SettingsAuthUI settingsAuthUI = this.f151699d;
        settingsAuthUI.O6().f271851b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        is4.a.B(settingsAuthUI);
        settingsAuthUI.f150937m = Math.min(Math.max(settingsAuthUI.O6().f271851b.getMeasuredHeight(), 0), is4.a.k(settingsAuthUI));
        settingsAuthUI.O6().f271851b.getMeasuredHeight();
        int i17 = settingsAuthUI.f150937m;
        if (SettingsAuthUI.M6(settingsAuthUI)) {
            settingsAuthUI.Q6(true);
            SettingsAuthUI.L6(settingsAuthUI);
        }
    }
}

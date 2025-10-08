package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes4.dex */
public final class f8 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAuthUI f151558d;

    public f8(SettingsAuthUI settingsAuthUI) {
        this.f151558d = settingsAuthUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        SettingsAuthUI settingsAuthUI = this.f151558d;
        View view = settingsAuthUI.f150933f;
        kotlin.jvm.internal.o.d(view);
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        View view2 = settingsAuthUI.f150933f;
        kotlin.jvm.internal.o.d(view2);
        settingsAuthUI.f150934g = view2.getMeasuredHeight();
        int i16 = settingsAuthUI.f150934g;
        if (SettingsAuthUI.M6(settingsAuthUI)) {
            settingsAuthUI.Q6(true);
            SettingsAuthUI.L6(settingsAuthUI);
        }
    }
}

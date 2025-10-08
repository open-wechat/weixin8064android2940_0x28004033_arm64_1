package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.ui.widget.button.WeButton;

/* loaded from: classes7.dex */
public final class nd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestEnvironmentUI f151848d;

    public nd(SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI) {
        this.f151848d = settingsHearingAidTestEnvironmentUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI = this.f151848d;
        WeButton weButton = settingsHearingAidTestEnvironmentUI.f151039e;
        if (weButton == null) {
            kotlin.jvm.internal.o.o("mBtnStart");
            throw null;
        }
        int width = weButton.getWidth();
        WeButton weButton2 = settingsHearingAidTestEnvironmentUI.f151039e;
        if (weButton2 == null) {
            kotlin.jvm.internal.o.o("mBtnStart");
            throw null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, weButton2.getHeight());
        WeButton weButton3 = settingsHearingAidTestEnvironmentUI.f151039e;
        if (weButton3 == null) {
            kotlin.jvm.internal.o.o("mBtnStart");
            throw null;
        }
        layoutParams.leftMargin = weButton3.getLeft();
        WeButton weButton4 = settingsHearingAidTestEnvironmentUI.f151039e;
        if (weButton4 == null) {
            kotlin.jvm.internal.o.o("mBtnStart");
            throw null;
        }
        layoutParams.topMargin = weButton4.getTop();
        View view = settingsHearingAidTestEnvironmentUI.f151052z5;
        if (view != null) {
            view.setLayoutParams(layoutParams);
        } else {
            kotlin.jvm.internal.o.o("mBtnStartView");
            throw null;
        }
    }
}

package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;

/* loaded from: classes7.dex */
public class m3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeIntro f163168d;

    public m3(SettingsTeenModeIntro settingsTeenModeIntro) {
        this.f163168d = settingsTeenModeIntro;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExpandTouchDelegate.expand(this.f163168d.f162947f, 50, 50, 50, 50);
    }
}

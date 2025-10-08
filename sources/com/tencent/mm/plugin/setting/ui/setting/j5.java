package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class j5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingMessageRingtoneUI f151694d;

    public j5(SettingMessageRingtoneUI settingMessageRingtoneUI) {
        this.f151694d = settingMessageRingtoneUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        SettingMessageRingtoneUI.L6(this.f151694d);
        return true;
    }
}

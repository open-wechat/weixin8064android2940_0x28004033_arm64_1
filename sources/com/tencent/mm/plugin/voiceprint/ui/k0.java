package com.tencent.mm.plugin.voiceprint.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class k0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintStateSettingUI f166204d;

    public k0(VoicePrintStateSettingUI voicePrintStateSettingUI) {
        this.f166204d = voicePrintStateSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f166204d.finish();
        return true;
    }
}

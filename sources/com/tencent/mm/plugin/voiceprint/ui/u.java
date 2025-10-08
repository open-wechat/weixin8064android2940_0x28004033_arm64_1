package com.tencent.mm.plugin.voiceprint.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoiceLoginUI f166221d;

    public u(VoiceLoginUI voiceLoginUI) {
        this.f166221d = voiceLoginUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = VoiceLoginUI.f166140z;
        VoiceLoginUI voiceLoginUI = this.f166221d;
        voiceLoginUI.setResult(0);
        voiceLoginUI.finish();
        return true;
    }
}

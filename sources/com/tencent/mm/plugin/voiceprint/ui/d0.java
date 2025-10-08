package com.tencent.mm.plugin.voiceprint.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class d0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintCreateFinishUI f166184d;

    public d0(VoicePrintCreateFinishUI voicePrintCreateFinishUI) {
        this.f166184d = voicePrintCreateFinishUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        this.f166184d.finish();
        return true;
    }
}

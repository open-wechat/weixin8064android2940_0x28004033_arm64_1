package com.tencent.mm.plugin.fts.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class b1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseVoiceSearchUI f129705d;

    public b1(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        this.f129705d = fTSBaseVoiceSearchUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f129705d.finish();
        return true;
    }
}

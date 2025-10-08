package com.tencent.mm.plugin.setting.ui.setting;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a8 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAuthUI f151379d;

    public a8(SettingsAuthUI settingsAuthUI) {
        this.f151379d = settingsAuthUI;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 1, 0, this.f151379d.getString(R.string.ipd));
    }
}

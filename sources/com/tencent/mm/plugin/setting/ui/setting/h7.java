package com.tencent.mm.plugin.setting.ui.setting;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class h7 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ k7 f151630d;

    public h7(k7 k7Var) {
        this.f151630d = k7Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(this.f151630d.f151734d.getString(R.string.sr));
    }
}

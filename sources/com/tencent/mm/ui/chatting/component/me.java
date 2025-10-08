package com.tencent.mm.ui.chatting.component;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class me implements View.OnCreateContextMenuListener {
    public me(pe peVar) {
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 0, 0, view.getContext().getString(R.string.i4p));
        contextMenu.add(0, 1, 1, view.getContext().getString(R.string.i4h));
    }
}

package com.tencent.mm.ui.chatting.presenter;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class n2 implements View.OnCreateContextMenuListener {
    public n2(p2 p2Var) {
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 0, 0, view.getContext().getString(R.string.i29));
        contextMenu.add(0, 2, 0, view.getContext().getString(R.string.fgq));
        contextMenu.add(0, 3, 0, view.getContext().getString(R.string.b3p));
    }
}

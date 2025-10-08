package com.tencent.mm.plugin.remittance.ui;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class g5 implements View.OnCreateContextMenuListener {
    public g5(j5 j5Var) {
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(view.getContext().getString(R.string.sr));
    }
}

package com.tencent.mm.plugin.finder.ui;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class o1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBlockListSearchUI f121871d;

    public o1(FinderBlockListSearchUI finderBlockListSearchUI) {
        this.f121871d = finderBlockListSearchUI;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (contextMenu != null) {
            this.f121871d.getClass();
            contextMenu.add(0, 0, 0, R.string.eoj);
        }
    }
}

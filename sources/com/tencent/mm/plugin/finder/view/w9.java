package com.tencent.mm.plugin.finder.view;

import android.view.ContextMenu;
import android.view.View;

/* loaded from: classes10.dex */
public final class w9 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ FinderGridGalleryView f125249d;

    public w9(FinderGridGalleryView finderGridGalleryView) {
        this.f125249d = finderGridGalleryView;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.clear();
        for (int i16 : this.f125249d.f123329e) {
            contextMenu.add(i16);
        }
    }
}

package com.tencent.mm.plugin.finder.feed;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class nm implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pm f102716d;

    public nm(pm pmVar) {
        this.f102716d = pmVar;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 10002, 0, this.f102716d.f102889d.getString(R.string.eu9));
    }
}

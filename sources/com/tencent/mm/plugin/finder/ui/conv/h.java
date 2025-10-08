package com.tencent.mm.plugin.finder.ui.conv;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class h implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f121341d;

    public h(k kVar) {
        this.f121341d = kVar;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        k kVar = this.f121341d;
        contextMenu.add(0, 1, 0, kVar.f121345a.getString(R.string.i29));
        contextMenu.add(0, 2, 0, kVar.f121345a.getString(R.string.b1o));
        contextMenu.add(0, 3, 0, kVar.f121345a.getString(R.string.f2n));
    }
}

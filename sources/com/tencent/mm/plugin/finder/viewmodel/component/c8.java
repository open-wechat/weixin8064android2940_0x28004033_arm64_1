package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c8 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f125955d;

    public c8(c75.s0 s0Var) {
        this.f125955d = s0Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 1, 0, this.f125955d.f20431e.getResources().getString(R.string.map));
    }
}

package com.tencent.mm.ui.chatting.presenter;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class x implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.f0 f190041d;

    public x(z zVar, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        this.f190041d = f0Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 0, 0, view.getContext().getString(R.string.i29));
        com.tencent.mm.ui.chatting.adapter.f0 f0Var = this.f190041d;
        if (!com.tencent.mm.storage.d3.d4(f0Var.f186768e) && !com.tencent.mm.storage.d3.h4(f0Var.f186768e)) {
            contextMenu.add(0, 1, 0, view.getContext().getString(R.string.b1o));
        }
        contextMenu.add(0, 2, 0, view.getContext().getString(R.string.fgq));
        contextMenu.add(0, 3, 0, view.getContext().getString(R.string.b3p));
    }
}

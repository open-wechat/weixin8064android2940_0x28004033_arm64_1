package com.tencent.mm.ui.chatting.component;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ba implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fa f187042d;

    public ba(fa faVar) {
        this.f187042d = faVar;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.clear();
        fa faVar = this.f187042d;
        if (nt0.b2.W(faVar.f187376a.f186947d.v())) {
            contextMenu.add(0, 1, 0, faVar.f187376a.f186947d.g().getResources().getString(R.string.f46841b40));
        }
        contextMenu.add(0, 2, 0, faVar.f187376a.f186947d.g().getResources().getString(R.string.ayo));
    }
}

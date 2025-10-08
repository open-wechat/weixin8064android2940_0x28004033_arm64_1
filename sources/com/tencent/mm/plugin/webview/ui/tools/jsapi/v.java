package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class v implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175340d;

    public v(gj4.j jVar) {
        this.f175340d = jVar;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        gj4.j jVar = this.f175340d;
        contextMenu.add(0, 1, 0, js4.m.a(jVar.f247396a).getString(R.string.n0r));
        contextMenu.add(0, 2, 1, js4.m.a(jVar.f247396a).getString(R.string.n0y));
    }
}

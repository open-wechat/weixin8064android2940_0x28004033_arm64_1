package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class c0 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f172246d;

    public c0(g0 g0Var) {
        this.f172246d = g0Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g0 g0Var = this.f172246d;
        contextMenu.add(0, 1, 0, g0Var.f172282f.getString(R.string.u4));
        contextMenu.add(0, 2, 1, g0Var.f172282f.getString(R.string.uc));
    }
}

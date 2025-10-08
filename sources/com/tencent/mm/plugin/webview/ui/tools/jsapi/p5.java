package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class p5 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175211d;

    public p5(y0 y0Var) {
        this.f175211d = y0Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        y0 y0Var = this.f175211d;
        contextMenu.add(0, 1, 0, js4.m.a(y0Var.f175432d).getString(R.string.f46378u4));
        contextMenu.add(0, 2, 1, js4.m.a(y0Var.f175432d).getString(R.string.f46386uc));
    }
}

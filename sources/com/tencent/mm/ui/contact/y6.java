package com.tencent.mm.ui.contact;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class y6 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ int f194310d;

    public y6(a7 a7Var, int i16) {
        this.f194310d = i16;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(this.f194310d, 0, 0, R.string.bf9);
    }
}

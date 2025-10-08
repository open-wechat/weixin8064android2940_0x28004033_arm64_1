package com.tencent.mm.ui.contact;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class l5 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ n5 f194068d;

    public l5(n5 n5Var) {
        this.f194068d = n5Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(this.f194068d.f194092d.getResources().getString(R.string.t0));
    }
}

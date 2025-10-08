package com.tencent.mm.plugin.component.editor;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorFileUI f91213d;

    public u(EditorFileUI editorFileUI) {
        this.f91213d = editorFileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f91213d.getContext(), 1, false);
        i1Var.f198461i = new s(this);
        i1Var.f198469q = new t(this);
        i1Var.u();
        return true;
    }
}

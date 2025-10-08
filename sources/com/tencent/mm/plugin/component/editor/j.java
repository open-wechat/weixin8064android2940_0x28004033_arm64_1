package com.tencent.mm.plugin.component.editor;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorFileUI f91152d;

    public j(EditorFileUI editorFileUI) {
        this.f91152d = editorFileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f91152d.finish();
        return true;
    }
}

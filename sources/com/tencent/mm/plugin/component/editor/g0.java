package com.tencent.mm.plugin.component.editor;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class g0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorImageUI f91138d;

    public g0(EditorImageUI editorImageUI) {
        this.f91138d = editorImageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f91138d.f91058f.a(false);
        return true;
    }
}

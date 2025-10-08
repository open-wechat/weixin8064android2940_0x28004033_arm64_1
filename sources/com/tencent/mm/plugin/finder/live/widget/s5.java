package com.tencent.mm.plugin.finder.live.widget;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s5 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f113119d;

    public s5(u5 u5Var) {
        this.f113119d = u5Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        u5 u5Var = this.f113119d;
        contextMenu.add(0, u5Var.L, 0, u5Var.f111497e.getResources().getString(R.string.d4t));
    }
}

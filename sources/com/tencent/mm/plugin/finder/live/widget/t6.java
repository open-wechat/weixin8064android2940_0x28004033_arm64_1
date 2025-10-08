package com.tencent.mm.plugin.finder.live.widget;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class t6 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f113196d;

    public t6(v6 v6Var) {
        this.f113196d = v6Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        v6 v6Var = this.f113196d;
        contextMenu.add(0, v6Var.K, 0, v6Var.f111497e.getResources().getString(R.string.ef8));
    }
}

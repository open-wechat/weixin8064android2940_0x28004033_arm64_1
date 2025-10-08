package com.tencent.mm.plugin.finder.view;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class q3 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f124817d;

    public q3(FinderCollapsibleTextView finderCollapsibleTextView) {
        this.f124817d = finderCollapsibleTextView;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 0, 0, this.f124817d.getContext().getString(R.string.f46330sr));
    }
}

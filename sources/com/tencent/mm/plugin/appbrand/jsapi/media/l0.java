package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class l0 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f77071d;

    public l0(r0 r0Var) {
        this.f77071d = r0Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        r0 r0Var = this.f77071d;
        contextMenu.add(0, 1, 0, r0Var.f77175a.getContext().getString(R.string.f46378u4));
        contextMenu.add(0, 2, 1, r0Var.f77175a.getContext().getString(R.string.f46386uc));
    }
}

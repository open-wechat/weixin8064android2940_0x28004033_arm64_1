package com.tencent.mm.ui.chatting.component;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class g implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f187391a;

    public g(int i16, j jVar) {
        this.f187391a = jVar;
    }

    @Override // tw4.n4
    public final void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        g4Var.c(0, 1, 0, this.f187391a.f186947d.g().getResources().getString(R.string.b3p), R.raw.icons_filled_delete);
    }
}

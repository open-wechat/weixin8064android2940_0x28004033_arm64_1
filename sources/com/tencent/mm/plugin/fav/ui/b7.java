package com.tencent.mm.plugin.fav.ui;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b7 implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q7 f94960a;

    public b7(int i16, q7 q7Var, int i17) {
        this.f94960a = q7Var;
    }

    @Override // tw4.n4
    public final void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        q7 q7Var = this.f94960a;
        g4Var.c(0, 1, 0, q7Var.f95674a.getResources().getString(R.string.c9e), R.raw.icons_outlined_quote_pencil);
        g4Var.c(0, 2, 0, q7Var.f95674a.getResources().getString(R.string.c9d), R.raw.icons_filled_delete);
    }
}

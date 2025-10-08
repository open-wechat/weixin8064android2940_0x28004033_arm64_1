package com.tencent.mm.plugin.finder.ui.fav;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import tw4.g4;
import tw4.n4;

/* loaded from: classes2.dex */
public final class m implements n4 {

    /* renamed from: a */
    public final /* synthetic */ o f121506a;

    /* renamed from: b */
    public final /* synthetic */ View f121507b;

    public m(o oVar, View view) {
        this.f121506a = oVar;
        this.f121507b = view;
    }

    @Override // tw4.n4
    public final void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.c(0, this.f121506a.f121514m, 0, this.f121507b.getContext().getResources().getString(R.string.dec), R.raw.icons_filled_delete);
    }
}

package com.tencent.mm.ui.chatting.component;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class m implements tw4.n4 {

    /* renamed from: a */
    public final /* synthetic */ o f187752a;

    public m(int i16, o oVar) {
        this.f187752a = oVar;
    }

    @Override // tw4.n4
    public final void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        g4Var.c(0, 1, 0, this.f187752a.f186947d.g().getResources().getString(R.string.b3p), R.raw.icons_filled_delete);
    }
}

package com.tencent.mm.plugin.fav.ui.gallery;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import tw4.g4;
import tw4.n4;

/* loaded from: classes13.dex */
public class b1 implements n4 {

    /* renamed from: a */
    public final /* synthetic */ d1 f95337a;

    public b1(d1 d1Var) {
        this.f95337a = d1Var;
    }

    @Override // tw4.n4
    public void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.c(0, 1, 0, this.f95337a.f95344d.f95354n.f95356d.getResources().getString(R.string.cbi), R.raw.icons_filled_multiple_choice);
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class em implements tw4.n4 {

    /* renamed from: a */
    public final /* synthetic */ hm f190950a;

    public em(hm hmVar) {
        this.f190950a = hmVar;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            return;
        }
        int iC = gtVar.c();
        boolean z16 = gtVar instanceof im;
        hm hmVar = this.f190950a;
        if (z16) {
            vn0.b bVar = ((im) gtVar).R;
            hmVar.f191426h = bVar.f384990a;
            hmVar.f191427i = bVar.f384991b;
            hmVar.f191425g = false;
        } else if (gtVar instanceof bm) {
            hmVar.f191428m = ((bm) gtVar).R;
            hmVar.f191425g = true;
        }
        g4Var.c(iC, 100, 0, hmVar.f191422d.q().getString(R.string.b3m), R.raw.icons_filled_copy);
    }
}

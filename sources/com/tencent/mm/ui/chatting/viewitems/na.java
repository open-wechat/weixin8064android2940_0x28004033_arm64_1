package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class na extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191864s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44660wv);
        la laVar = oa.f191978a;
        laVar.a(ziVar);
        ziVar.setTag(laVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.d(view);
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
        int iC = ((gt) tag).c();
        kotlin.jvm.internal.o.d(g4Var);
        nx4.c cVar = this.f191864s;
        kotlin.jvm.internal.o.d(cVar);
        g4Var.c(iC, 100, 0, cVar.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
        this.f191864s = cVar;
        la laVar = g0Var instanceof la ? (la) g0Var : null;
        if (laVar != null) {
            kotlin.jvm.internal.o.d(cVar);
            kotlin.jvm.internal.o.d(i8Var);
            kotlin.jvm.internal.o.d(str);
            laVar.b(laVar, cVar, i8Var, str, this, false);
        }
    }
}

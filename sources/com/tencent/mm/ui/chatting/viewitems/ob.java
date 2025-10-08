package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class ob implements tw4.n4 {

    /* renamed from: a */
    public final /* synthetic */ Context f191980a;

    /* renamed from: b */
    public final /* synthetic */ boolean f191981b;

    public ob(tb tbVar, Context context, boolean z16) {
        this.f191980a = context;
        this.f191981b = z16;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        Context context = this.f191980a;
        g4Var.c(0, 0, 0, context.getResources().getString(R.string.sr), R.raw.icons_filled_copy);
        g4Var.c(0, 1, 0, context.getResources().getString(R.string.gv1), R.raw.icons_filled_allselect);
        g4Var.c(0, 2, 0, context.getResources().getString(R.string.guy), R.raw.icons_filled_share);
        g4Var.c(0, 3, 0, context.getResources().getString(R.string.c__), R.raw.icons_filled_favorites);
        if (this.f191981b) {
            g4Var.c(0, 136, 0, view.getContext().getString(R.string.b3v), R.raw.icons_filled_quote);
        }
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class gb implements tw4.n4 {

    /* renamed from: a */
    public final /* synthetic */ Context f191083a;

    /* renamed from: b */
    public final /* synthetic */ db f191084b;

    /* renamed from: c */
    public final /* synthetic */ boolean f191085c;

    public gb(lb lbVar, Context context, db dbVar, boolean z16) {
        this.f191083a = context;
        this.f191084b = dbVar;
        this.f191085c = z16;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        Context context = this.f191083a;
        g4Var.c(0, 0, 0, context.getResources().getString(R.string.sr), R.raw.icons_filled_copy);
        db dbVar = this.f191084b;
        CharSequence charSequenceA = dbVar.f190794b.a();
        gt gtVar = (gt) dbVar.f190794b.getTag();
        int i16 = gtVar != null ? nt0.s9.i(gtVar.f180291a) : 0;
        if (i16 <= 0 || i16 >= charSequenceA.length()) {
            g4Var.c(0, 1, 0, context.getResources().getString(R.string.gv1), R.raw.icons_filled_allselect);
        }
        g4Var.c(0, 2, 0, context.getResources().getString(R.string.guy), R.raw.icons_filled_share);
        g4Var.c(0, 3, 0, context.getResources().getString(R.string.c__), R.raw.icons_filled_favorites);
        if (this.f191085c) {
            g4Var.c(0, 136, 0, view.getContext().getString(R.string.b3v), R.raw.icons_filled_quote);
        }
    }
}

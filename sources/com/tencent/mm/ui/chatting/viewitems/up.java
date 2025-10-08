package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class up implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f192830a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cq f192831b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f192832c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f192833d;

    public up(pp ppVar, Context context, cq cqVar, boolean z16, boolean z17) {
        this.f192830a = context;
        this.f192831b = cqVar;
        this.f192832c = z16;
        this.f192833d = z17;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        Context context = this.f192830a;
        g4Var.c(0, 0, 0, context.getResources().getString(R.string.f46330sr), R.raw.icons_filled_copy);
        cq cqVar = this.f192831b;
        CharSequence charSequenceA = cqVar.f190748b.a();
        gt gtVar = (gt) cqVar.f190748b.getTag();
        int i16 = gtVar != null ? nt0.s9.i(gtVar.f180291a) : 0;
        if (i16 <= 0 || i16 >= charSequenceA.length()) {
            g4Var.c(0, 1, 0, context.getResources().getString(R.string.f48353gv1), R.raw.icons_filled_allselect);
        }
        g4Var.c(0, 2, 0, context.getResources().getString(R.string.guy), R.raw.icons_filled_share);
        g4Var.c(0, 3, 0, context.getResources().getString(R.string.c__), R.raw.icons_filled_favorites);
        if (!this.f192832c) {
            g4Var.c(0, 4, 0, context.getResources().getString(R.string.f46845b44), R.raw.icons_filled_search_logo);
        }
        if (this.f192833d) {
            g4Var.c(0, 136, 0, view.getContext().getString(R.string.b3v), R.raw.icons_filled_quote);
        }
        cqVar.f190754h.X = null;
    }
}

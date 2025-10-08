package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class np implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f191905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cq f191906b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f191907c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f191908d;

    public np(ip ipVar, Context context, cq cqVar, boolean z16, boolean z17) {
        this.f191905a = context;
        this.f191906b = cqVar;
        this.f191907c = z16;
        this.f191908d = z17;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        Context context = this.f191905a;
        g4Var.c(0, 0, 0, context.getResources().getString(R.string.f46330sr), R.raw.icons_filled_copy);
        cq cqVar = this.f191906b;
        CharSequence charSequenceA = cqVar.f190748b.a();
        gt gtVar = (gt) cqVar.f190748b.getTag();
        int i16 = gtVar != null ? nt0.s9.i(gtVar.f180291a) : 0;
        if (i16 <= 0 || i16 >= charSequenceA.length()) {
            g4Var.c(0, 1, 0, context.getResources().getString(R.string.f48353gv1), R.raw.icons_filled_allselect);
        }
        g4Var.c(0, 2, 0, context.getResources().getString(R.string.guy), R.raw.icons_filled_share);
        g4Var.c(0, 3, 0, context.getResources().getString(R.string.c__), R.raw.icons_filled_favorites);
        if (!this.f191907c) {
            g4Var.c(0, 4, 0, context.getResources().getString(R.string.f46845b44), R.raw.icons_filled_search_logo);
        }
        if (this.f191908d) {
            g4Var.c(0, 136, 0, view.getContext().getString(R.string.b3v), R.raw.icons_filled_quote);
        }
        cqVar.f190754h.X = null;
    }
}

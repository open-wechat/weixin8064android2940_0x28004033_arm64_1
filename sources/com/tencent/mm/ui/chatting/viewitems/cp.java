package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class cp implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cq f190743a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190744b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190745c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f190746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f190747e;

    public cp(cq cqVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, Context context, boolean z16) {
        this.f190743a = cqVar;
        this.f190744b = cVar;
        this.f190745c = i8Var;
        this.f190746d = context;
        this.f190747e = z16;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        cq cqVar = this.f190743a;
        int length = cqVar.f190751e.getContentView().a().length();
        if (((com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) this.f190744b.f315255c.a(hx4.y1.class))).p0(this.f190745c.getMsgId()) == kq.Transforming) {
            g4Var.add(0, 121, 0, R.string.f46846b45);
            return;
        }
        g4Var.c(0, 0, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
        gt gtVar = (gt) cqVar.f190751e.getContentView().getTag();
        int i16 = gtVar != null ? nt0.s9.i(gtVar.f180291a) : 0;
        if (i16 <= 0 || i16 >= length) {
            g4Var.c(0, 1, 0, this.f190746d.getResources().getString(R.string.f48353gv1), R.raw.icons_filled_allselect);
        }
        g4Var.c(0, 2, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
        oq4.l.g("favorite");
        g4Var.c(0, 3, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
        if (this.f190747e) {
            return;
        }
        g4Var.c(0, 4, 0, view.getContext().getString(R.string.f46845b44), R.raw.icons_filled_search_logo);
    }
}

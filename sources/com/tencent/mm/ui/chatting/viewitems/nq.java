package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class nq implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nr f191909a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191910b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191911c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f191912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f191913e;

    public nq(nr nrVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, Context context, boolean z16) {
        this.f191909a = nrVar;
        this.f191910b = cVar;
        this.f191911c = i8Var;
        this.f191912d = context;
        this.f191913e = z16;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        nr nrVar = this.f191909a;
        int length = nrVar.f191921i.getContentView().a().length();
        hx4.y1 y1Var = (hx4.y1) this.f191910b.f315255c.a(hx4.y1.class);
        com.tencent.mm.storage.i8 i8Var = this.f191911c;
        com.tencent.mm.ui.chatting.component.bj bjVar = (com.tencent.mm.ui.chatting.component.bj) y1Var;
        if (bjVar.p0(i8Var.getMsgId()) == kq.Transforming) {
            g4Var.add(0, 121, 0, R.string.f46846b45);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(bjVar.o0(i8Var.getMsgId(), i8Var.I0()))) {
            return;
        }
        g4Var.c(0, 0, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
        gt gtVar = (gt) nrVar.f191921i.getContentView().getTag();
        int i16 = gtVar != null ? nt0.s9.i(gtVar.f180291a) : 0;
        if (i16 <= 0 || i16 >= length) {
            g4Var.c(0, 1, 0, this.f191912d.getResources().getString(R.string.f48353gv1), R.raw.icons_filled_allselect);
        }
        g4Var.c(0, 2, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
        oq4.l.g("favorite");
        g4Var.c(0, 3, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
        if (this.f191913e) {
            return;
        }
        g4Var.c(0, 4, 0, view.getContext().getString(R.string.f46845b44), R.raw.icons_filled_search_logo);
    }
}

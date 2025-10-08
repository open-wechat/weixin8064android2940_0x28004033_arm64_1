package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class wq implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nr f192994a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192995b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192996c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f192997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f192998e;

    public wq(nr nrVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, Context context, boolean z16) {
        this.f192994a = nrVar;
        this.f192995b = cVar;
        this.f192996c = i8Var;
        this.f192997d = context;
        this.f192998e = z16;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        nr nrVar = this.f192994a;
        int length = nrVar.f191920h.getContentView().a().length();
        hx4.y1 y1Var = (hx4.y1) this.f192995b.f315255c.a(hx4.y1.class);
        com.tencent.mm.storage.i8 i8Var = this.f192996c;
        com.tencent.mm.ui.chatting.component.bj bjVar = (com.tencent.mm.ui.chatting.component.bj) y1Var;
        if (bjVar.p0(i8Var.getMsgId()) == kq.Transforming) {
            g4Var.add(0, 121, 0, R.string.f46846b45);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(bjVar.o0(i8Var.getMsgId(), i8Var.I0()))) {
            return;
        }
        g4Var.c(0, 0, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
        gt gtVar = (gt) nrVar.f191920h.getContentView().getTag();
        int i16 = gtVar != null ? nt0.s9.i(gtVar.f180291a) : 0;
        if (i16 <= 0 || i16 >= length) {
            g4Var.c(0, 1, 0, this.f192997d.getResources().getString(R.string.f48353gv1), R.raw.icons_filled_allselect);
        }
        g4Var.c(0, 2, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
        oq4.l.g("favorite");
        g4Var.c(0, 3, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
        if (this.f192998e) {
            return;
        }
        g4Var.c(0, 4, 0, view.getContext().getString(R.string.f46845b44), R.raw.icons_filled_search_logo);
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class zc implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f193186a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rc f193187b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f193188c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f193189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f193190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tc f193191f;

    public zc(tc tcVar, Context context, rc rcVar, boolean z16, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f193191f = tcVar;
        this.f193186a = context;
        this.f193187b = rcVar;
        this.f193188c = z16;
        this.f193189d = cVar;
        this.f193190e = i8Var;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) throws JSONException {
        g4Var.clear();
        Context context = this.f193186a;
        g4Var.c(0, 0, 0, context.getResources().getString(R.string.f46330sr), R.raw.icons_filled_copy);
        rc rcVar = this.f193187b;
        CharSequence charSequenceA = rcVar.f192268b.a();
        gt gtVar = (gt) rcVar.f192268b.getTag();
        int i16 = gtVar != null ? nt0.s9.i(gtVar.f180291a) : 0;
        if (i16 <= 0 || i16 >= charSequenceA.length()) {
            g4Var.c(0, 1, 0, context.getResources().getString(R.string.f48353gv1), R.raw.icons_filled_allselect);
        }
        g4Var.c(0, 2, 0, context.getResources().getString(R.string.guy), R.raw.icons_filled_share);
        g4Var.c(0, 3, 0, context.getResources().getString(R.string.c__), R.raw.icons_filled_favorites);
        g4Var.c(0, 4, 0, context.getResources().getString(R.string.f46845b44), R.raw.icons_filled_search_logo);
        if (this.f193188c) {
            g4Var.c(0, 136, 0, view.getContext().getString(R.string.b3v), R.raw.icons_filled_quote);
        }
        kj1.x xVar = (kj1.x) bv4.n0.c(kj1.x.class);
        tc tcVar = this.f193191f;
        String strDa = ((kj1.y) xVar).da(tcVar.f192656t.toString());
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strDa)) {
            rcVar.f192275i.X = new b0(tcVar, this.f193189d, strDa);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strDa)) {
            rcVar.f192275i.X = null;
        }
        this.f193191f.z(this.f193189d, this.f193190e, 1, !com.tencent.mm.sdk.platformtools.x8.K0(strDa), tcVar.f192656t.toString(), true, "65_" + nt0.kc.c(), 3);
    }
}

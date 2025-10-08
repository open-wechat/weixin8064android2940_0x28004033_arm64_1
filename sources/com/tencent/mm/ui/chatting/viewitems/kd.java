package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class kd implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f191638a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f191639b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ rc f191640c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191642e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ed f191643f;

    public kd(ed edVar, Context context, boolean z16, rc rcVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f191643f = edVar;
        this.f191638a = context;
        this.f191639b = z16;
        this.f191640c = rcVar;
        this.f191641d = cVar;
        this.f191642e = i8Var;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) throws JSONException {
        g4Var.clear();
        Context context = this.f191638a;
        g4Var.c(0, 0, 0, context.getResources().getString(R.string.f46330sr), R.raw.icons_filled_copy);
        g4Var.c(0, 1, 0, context.getResources().getString(R.string.f48353gv1), R.raw.icons_filled_allselect);
        g4Var.c(0, 2, 0, context.getResources().getString(R.string.guy), R.raw.icons_filled_share);
        g4Var.c(0, 3, 0, context.getResources().getString(R.string.c__), R.raw.icons_filled_favorites);
        g4Var.c(0, 4, 0, context.getResources().getString(R.string.f46845b44), R.raw.icons_filled_search_logo);
        if (this.f191639b) {
            g4Var.c(0, 136, 0, view.getContext().getString(R.string.b3v), R.raw.icons_filled_quote);
        }
        kj1.x xVar = (kj1.x) bv4.n0.c(kj1.x.class);
        ed edVar = this.f191643f;
        String strDa = ((kj1.y) xVar).da(edVar.f190888t.toString());
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(strDa);
        rc rcVar = this.f191640c;
        if (!zK0) {
            rcVar.f192275i.X = new b0(edVar, this.f191641d, strDa);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strDa)) {
            rcVar.f192275i.X = null;
        }
        this.f191643f.z(this.f191641d, this.f191642e, 1, !com.tencent.mm.sdk.platformtools.x8.K0(strDa), edVar.f190888t.toString(), true, "65_" + nt0.kc.c(), 3);
    }
}

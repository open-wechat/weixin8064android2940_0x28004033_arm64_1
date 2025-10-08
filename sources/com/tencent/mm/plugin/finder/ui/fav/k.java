package com.tencent.mm.plugin.finder.ui.fav;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import sf2.j5;
import tw4.t4;

/* loaded from: classes2.dex */
public final class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f121503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f121504e;

    public k(o oVar, int i16) {
        this.f121503d = oVar;
        this.f121504e = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        o oVar = this.f121503d;
        if (itemId == oVar.f121515n) {
            ArrayList arrayListC = oVar.c();
            int i17 = this.f121504e;
            long itemId2 = ((j5) arrayListC.get(i17)).getItemId();
            m2.j("FinderGlobalFavPresenter", "[handleDelete] positiveClick remove id: " + itemId2, null);
            ((yz.q) ((zz.u) n0.c(zz.u.class))).aa(oVar.v(i17, itemId2));
            oVar.e().i(ph5.b0.c(Integer.valueOf(i17)));
        }
    }
}

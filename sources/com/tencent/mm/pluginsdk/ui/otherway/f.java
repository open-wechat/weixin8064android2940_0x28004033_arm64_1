package com.tencent.mm.pluginsdk.ui.otherway;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes6.dex */
public final class f implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f180503d;

    public f(t tVar) {
        this.f180503d = tVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        t tVar = this.f180503d;
        m2.j(tVar.g(), "onMMMenuItemSelected, menuItem: " + menuItem + ", i: " + i16, null);
        u uVar = (u) tVar.f180576l.get(Integer.valueOf(menuItem.getItemId()));
        if (uVar != null) {
            z60.i.f442042a.d(tVar.f180565a, tVar.f180566b.f178984g, new e(tVar, uVar));
            y60.b bVar = tVar.f180574j;
            if (bVar != null) {
                int itemId = menuItem.getItemId();
                uVar.a();
                bVar.a(uVar, itemId, "view_clk");
            }
        }
    }
}

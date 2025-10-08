package com.tencent.mm.plugin.finder.live.view;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class qa implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab f110237d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rc2.n2 f110238e;

    public qa(ab abVar, rc2.n2 n2Var) {
        this.f110237d = abVar;
        this.f110238e = n2Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        n82.b bVar;
        int itemId = menuItem.getItemId();
        ab abVar = this.f110237d;
        if (itemId == abVar.P) {
            abVar.getClass();
            tb2.e eVar = qb2.nc.E;
            if (eVar == null || (bVar = eVar.f363005i) == null) {
                return;
            }
            kotlinx.coroutines.l.d(bVar, null, null, new ma(abVar, this.f110238e, null), 3, null);
        }
    }
}

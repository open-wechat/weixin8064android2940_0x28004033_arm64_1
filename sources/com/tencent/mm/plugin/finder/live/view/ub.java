package com.tencent.mm.plugin.finder.live.view;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class ub implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wb f110316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f110317e;

    public ub(wb wbVar, long j16) {
        this.f110316d = wbVar;
        this.f110317e = j16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        di5.l lVar;
        int itemId = menuItem.getItemId();
        wb wbVar = this.f110316d;
        if (itemId != wbVar.X || (lVar = wbVar.V) == null) {
            return;
        }
        lVar.invoke(Long.valueOf(this.f110317e));
    }
}

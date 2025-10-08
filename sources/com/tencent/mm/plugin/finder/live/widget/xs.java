package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class xs implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f113650d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f113651e;

    public xs(zs zsVar, di5.a aVar) {
        this.f113650d = zsVar;
        this.f113651e = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == this.f113650d.T) {
            this.f113651e.invoke();
        }
    }
}

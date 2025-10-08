package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class l10 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f126970d;

    public l10(di5.a aVar) {
        this.f126970d = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            this.f126970d.invoke();
        }
    }
}

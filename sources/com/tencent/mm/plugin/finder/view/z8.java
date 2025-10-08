package com.tencent.mm.plugin.finder.view;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class z8 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f125420d;

    public z8(di5.a aVar) {
        this.f125420d = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 4) {
            this.f125420d.invoke();
        }
    }
}

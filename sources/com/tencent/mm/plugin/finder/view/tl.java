package com.tencent.mm.plugin.finder.view;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class tl implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f125093d;

    public tl(di5.a aVar) {
        this.f125093d = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1000) {
            this.f125093d.invoke();
        }
    }
}

package com.tencent.mm.plugin.finder.profile.uic;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class ca implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f116659e;

    public ca(lb lbVar, boolean z16) {
        this.f116658d = lbVar;
        this.f116659e = z16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 10011) {
            this.f116658d.F3(!this.f116659e, true);
        }
    }
}

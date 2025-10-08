package com.tencent.mm.plugin.finder.profile.uic;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class e9 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116727d;

    public e9(lb lbVar) {
        this.f116727d = lbVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.b0.e(this.f116727d.Q3().getText());
        }
    }
}

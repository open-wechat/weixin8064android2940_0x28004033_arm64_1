package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MenuItem;
import wq4.ss0;

/* loaded from: classes.dex */
public final class e8 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.j0 f126206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f126207e;

    public e8(sf2.j0 j0Var, l8 l8Var) {
        this.f126206d = j0Var;
        this.f126207e = l8Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ss0 ss0Var;
        if (menuItem.getItemId() != 1 || (ss0Var = (ss0) this.f126206d.f355421d.getCustom(0)) == null) {
            return;
        }
        long j16 = ss0Var.getLong(0);
        ah0.v.S(new g32.w(j16).j(), new d8(this.f126207e, j16));
    }
}

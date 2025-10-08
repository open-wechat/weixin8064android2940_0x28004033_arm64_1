package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MenuItem;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class qz implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ i00 f108031d;

    /* renamed from: e */
    public final /* synthetic */ rv1 f108032e;

    /* renamed from: f */
    public final /* synthetic */ qd2.y f108033f;

    /* renamed from: g */
    public final /* synthetic */ int f108034g;

    /* renamed from: h */
    public final /* synthetic */ String f108035h;

    public qz(i00 i00Var, rv1 rv1Var, qd2.y yVar, int i16, String str) {
        this.f108031d = i00Var;
        this.f108032e = rv1Var;
        this.f108033f = yVar;
        this.f108034g = i16;
        this.f108035h = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 4) {
            rz.d(this.f108031d, this.f108032e, this.f108033f, this.f108034g, this.f108035h);
        }
    }
}

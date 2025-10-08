package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class pe implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ qo4.w1 f81917d;

    /* renamed from: e */
    public final /* synthetic */ re f81918e;

    /* renamed from: f */
    public final /* synthetic */ Context f81919f;

    /* renamed from: g */
    public final /* synthetic */ h7 f81920g;

    /* renamed from: h */
    public final /* synthetic */ ke f81921h;

    public pe(qo4.w1 w1Var, re reVar, Context context, h7 h7Var, ke keVar) {
        this.f81917d = w1Var;
        this.f81918e = reVar;
        this.f81919f = context;
        this.f81920g = h7Var;
        this.f81921h = keVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem instanceof tw4.h4) {
            oe oeVar = new oe(this.f81918e, this.f81919f, this.f81920g, this.f81921h);
            ((com.tencent.mm.pluginsdk.forward.m) this.f81917d).Fa((tw4.h4) menuItem, oeVar);
        }
    }
}

package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.view.MenuItem;
import tw4.h4;
import tw4.t4;
import wq4.om2;

/* loaded from: classes2.dex */
public final class v implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f115566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f115567e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f115568f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ om2 f115569g;

    public v(qo4.w1 w1Var, m0 m0Var, Context context, om2 om2Var) {
        this.f115566d = w1Var;
        this.f115567e = m0Var;
        this.f115568f = context;
        this.f115569g = om2Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        u uVar = new u(this.f115567e, this.f115568f, this.f115569g);
        ((com.tencent.mm.pluginsdk.forward.m) this.f115566d).Fa((h4) menuItem, uVar);
    }
}

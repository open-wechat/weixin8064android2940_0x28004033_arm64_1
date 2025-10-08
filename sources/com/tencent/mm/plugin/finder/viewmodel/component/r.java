package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class r implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f127563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f127564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f127565f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127566g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x f127567h;

    public r(w wVar, Context context, String str, c75.s0 s0Var, x xVar) {
        this.f127563d = wVar;
        this.f127564e = context;
        this.f127565f = str;
        this.f127566g = s0Var;
        this.f127567h = xVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        w wVar = this.f127563d;
        wVar.getClass();
        if (itemId == 10021) {
            Context context = this.f127564e;
            kotlin.jvm.internal.o.f(context, "$context");
            w.n(wVar, context, this.f127565f, false);
            wVar.o(this.f127566g, this.f127567h);
            wVar.f128142e = null;
        }
    }
}

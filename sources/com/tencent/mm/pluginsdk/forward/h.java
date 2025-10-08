package com.tencent.mm.pluginsdk.forward;

import android.view.MenuItem;
import tw4.h4;
import tw4.t4;

/* loaded from: classes.dex */
public final class h implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f178495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f178496e;

    public h(m mVar, di5.l lVar) {
        this.f178495d = mVar;
        this.f178496e = lVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        g gVar = new g(this.f178496e);
        this.f178495d.Fa((h4) menuItem, gVar);
    }
}

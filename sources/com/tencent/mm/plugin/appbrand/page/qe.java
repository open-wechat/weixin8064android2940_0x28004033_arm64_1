package com.tencent.mm.plugin.appbrand.page;

import android.content.res.Resources;
import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class qe implements tw4.s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f81954a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f81955b;

    public qe(qo4.w1 w1Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f81954a = w1Var;
        this.f81955b = i1Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        if (menuItem instanceof tw4.h4) {
            ((com.tencent.mm.pluginsdk.forward.m) this.f81954a).Ka(this.f81955b, (tw4.h4) menuItem, 3);
        }
    }
}

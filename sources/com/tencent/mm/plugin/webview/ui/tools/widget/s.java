package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.res.Resources;
import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class s implements tw4.s4 {

    /* renamed from: a */
    public final /* synthetic */ qo4.w1 f177355a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f177356b;

    public s(qo4.w1 w1Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f177355a = w1Var;
        this.f177356b = i1Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        if (menuItem instanceof tw4.h4) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f177356b;
            kotlin.jvm.internal.o.d(i1Var);
            ((com.tencent.mm.pluginsdk.forward.m) this.f177355a).Ka(i1Var, (tw4.h4) menuItem, 3);
        }
    }
}

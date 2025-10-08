package com.tencent.mm.plugin.finder.playlist;

import android.view.MenuItem;
import tw4.h4;
import tw4.s4;

/* loaded from: classes2.dex */
public final class w implements s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f115579a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f115580b;

    public w(qo4.w1 w1Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f115579a = w1Var;
        this.f115580b = i1Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        ((com.tencent.mm.pluginsdk.forward.m) this.f115579a).Ia(this.f115580b, (h4) menuItem);
    }
}

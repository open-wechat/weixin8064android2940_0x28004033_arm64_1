package com.tencent.mm.plugin.finder.feed;

import android.view.View;

/* loaded from: classes3.dex */
public final class th implements c75.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wh f103226d;

    public th(wh whVar) {
        this.f103226d = whVar;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0) {
            return true;
        }
        wh whVar = this.f103226d;
        if (iX >= whVar.f105122d.f101335o.size()) {
            return true;
        }
        Object obj = whVar.f105122d.f101335o.get(iX);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        StringBuilder sb6 = new StringBuilder("onLongClick ");
        sb6.append(iX);
        sb6.append(" id:");
        d52.c cVar = ((d52.b) obj).f208196d;
        sb6.append(cVar.i());
        sb6.append(" commentId:");
        sb6.append(cVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyViewCallback", sb6.toString(), null);
        return true;
    }
}

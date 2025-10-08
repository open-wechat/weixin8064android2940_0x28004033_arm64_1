package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o20 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ x20 f112664d;

    public o20(x20 x20Var) {
        this.f112664d = x20Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        x20 x20Var = this.f112664d;
        Object obj = x20Var.f113608q.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        if (((qd2.p) obj).f335611d == 2) {
            int i17 = ((zd2.v0) x20Var.f113594c.P0(zd2.v0.class)).f444247x2;
            aj0.c cVar = x20Var.f113593b;
            if (i17 != 1) {
                aj0.c.e(cVar, aj0.b.f3836x2, null, 2, null);
                return;
            }
            ViewGroup viewGroup = x20Var.f113592a;
            tw4.u7.g(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.czl));
            aj0.c.e(cVar, aj0.b.f3830w2, null, 2, null);
        }
    }
}

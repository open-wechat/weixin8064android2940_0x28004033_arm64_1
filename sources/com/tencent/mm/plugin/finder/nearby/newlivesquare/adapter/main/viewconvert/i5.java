package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes7.dex */
public final class i5 implements c75.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug2.j0 f114808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m5 f114809e;

    public i5(ug2.j0 j0Var, m5 m5Var) {
        this.f114808d = j0Var;
        this.f114809e = m5Var;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return true;
        }
        int i17 = i16 - iX;
        sf2.j5 j5Var = (sf2.j5) ph5.n0.Y(this.f114808d.f372856e, i17);
        if (!(j5Var instanceof BaseFinderFeed)) {
            return true;
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
        if (!md2.j4.f304079a.C(baseFinderFeed)) {
            return true;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.ui.widget.dialog.i1 i1VarE1 = k4Var.e1(context, baseFinderFeed, 1005, this.f114809e.f114881h, new h5(this.f114808d, i17, j5Var, adapter, i16));
        if (i1VarE1 == null) {
            return true;
        }
        i1VarE1.u();
        return true;
    }
}

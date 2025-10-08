package com.tencent.mm.plugin.finder.feed;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class ti extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dj f103227d;

    public ti(dj djVar) {
        this.f103227d = djVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        dj djVar = this.f103227d;
        WxRecyclerAdapter wxRecyclerAdapter = djVar.f100712e;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        if (ph5.n0.Y(djVar.f100709b.e().getDataListJustForAdapter(), iT0 - wxRecyclerAdapter.X()) instanceof sf2.r1) {
            int dimension = (int) view.getContext().getResources().getDimension(R.dimen.f36506cn);
            int dimension2 = (int) view.getContext().getResources().getDimension(R.dimen.f36462bl);
            outRect.left = dimension;
            outRect.right = dimension;
            outRect.bottom = dimension2;
            outRect.top = dimension2;
        }
    }
}

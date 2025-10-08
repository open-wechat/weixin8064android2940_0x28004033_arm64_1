package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class h extends m2 {

    /* renamed from: d */
    public final /* synthetic */ l f115117d;

    public h(l lVar) {
        this.f115117d = lVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        List data;
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        l lVar = this.f115117d;
        c2 adapter = lVar.f115142l.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null) {
            return;
        }
        int iT0 = parent.t0(view);
        if (iT0 == 0) {
            outRect.left = 0;
        } else {
            outRect.left = is4.a.b(lVar.f115138h, 4);
        }
        if (iT0 == data.size() - 1) {
            outRect.right = is4.a.b(lVar.f115138h, 0);
        } else {
            outRect.right = is4.a.b(lVar.f115138h, 4);
        }
    }
}

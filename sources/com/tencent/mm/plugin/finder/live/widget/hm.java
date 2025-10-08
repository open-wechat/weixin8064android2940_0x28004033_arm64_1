package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public final class hm extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final /* synthetic */ im f111993d;

    public hm(im imVar) {
        this.f111993d = imVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        im imVar = this.f111993d;
        int size = imVar.f112106j.size();
        if (size == 1) {
            outRect.left = (imVar.f112099c - imVar.f112101e) / 2;
            return;
        }
        if (size == 2) {
            if (iT0 == 0) {
                outRect.left = imVar.f112102f;
                outRect.right = imVar.f112100d;
                return;
            }
            return;
        }
        if (iT0 == 0) {
            outRect.left = imVar.f112098b + imVar.f112103g;
        } else {
            outRect.left = imVar.f112098b;
        }
        if (iT0 == imVar.f112106j.size() - 1) {
            outRect.right = imVar.f112098b;
        }
    }
}

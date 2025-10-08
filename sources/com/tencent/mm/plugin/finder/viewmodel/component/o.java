package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class o extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final int f127237d;

    /* renamed from: e */
    public final int f127238e;

    public o(w wVar, int i16, int i17) {
        this.f127237d = i16;
        this.f127238e = i17;
    }

    @Override // androidx.recyclerview.widget.m2
    public void d(Rect outRect, int i16, RecyclerView parent) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(parent, "parent");
        outRect.set(0, 0, 0, 0);
        int i17 = i16 % 3;
        int i18 = this.f127237d;
        if (i17 == 0) {
            outRect.left = i18;
            outRect.right = 0;
            return;
        }
        outRect.left = this.f127238e;
        if (i17 == 2) {
            outRect.right = i18;
        } else {
            outRect.right = 0;
        }
    }
}

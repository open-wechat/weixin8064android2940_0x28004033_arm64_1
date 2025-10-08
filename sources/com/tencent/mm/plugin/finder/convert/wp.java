package com.tencent.mm.plugin.finder.convert;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class wp extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final int f99197d;

    /* renamed from: e */
    public final int f99198e;

    public wp(bq bqVar, int i16, int i17) {
        this.f99197d = i16;
        this.f99198e = i17;
    }

    @Override // androidx.recyclerview.widget.m2
    public void d(Rect outRect, int i16, RecyclerView parent) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(parent, "parent");
        outRect.set(0, 0, 0, 0);
        int i17 = i16 % 3;
        int i18 = this.f99197d;
        if (i17 == 0) {
            outRect.left = i18;
            return;
        }
        outRect.left = this.f99198e;
        if (i17 == 2) {
            outRect.right = i18;
        }
    }
}

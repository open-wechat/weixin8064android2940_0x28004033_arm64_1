package com.tencent.mm.plugin.finder.view;

import android.view.MenuItem;
import android.widget.TextView;

/* loaded from: classes10.dex */
public final class x9 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ FinderGridGalleryView f125304d;

    public x9(FinderGridGalleryView finderGridGalleryView) {
        this.f125304d = finderGridGalleryView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FinderGridGalleryView finderGridGalleryView = this.f125304d;
        TextView textView = finderGridGalleryView.f123331g;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mediaTypeTv");
            throw null;
        }
        textView.setText(finderGridGalleryView.f123329e[i16]);
        y10.m0 m0Var = finderGridGalleryView.f123335n;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("queryService");
            throw null;
        }
        ((ft2.w1) m0Var).g(finderGridGalleryView.f123330f[i16]);
        qt2.g2 g2Var = finderGridGalleryView.f123334m;
        if (g2Var == null) {
            kotlin.jvm.internal.o.o("albumAdapter");
            throw null;
        }
        ((qt2.a) g2Var).f339700f.clear();
        qt2.g2 g2Var2 = finderGridGalleryView.f123334m;
        if (g2Var2 == null) {
            kotlin.jvm.internal.o.o("albumAdapter");
            throw null;
        }
        y10.m0 m0Var2 = finderGridGalleryView.f123335n;
        if (m0Var2 == null) {
            kotlin.jvm.internal.o.o("queryService");
            throw null;
        }
        ((qt2.a) g2Var2).f339704m = ((ft2.w1) m0Var2).f233544g;
        long jCurrentTimeMillis = System.currentTimeMillis();
        finderGridGalleryView.f123339r = jCurrentTimeMillis;
        y10.m0 m0Var3 = finderGridGalleryView.f123335n;
        if (m0Var3 == null) {
            kotlin.jvm.internal.o.o("queryService");
            throw null;
        }
        ft2.w1 w1Var = (ft2.w1) m0Var3;
        w1Var.e("", w1Var.f233544g, jCurrentTimeMillis);
    }
}

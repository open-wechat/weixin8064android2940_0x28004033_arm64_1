package com.google.android.material.appbar;

import android.view.View;
import g4.n0;
import g4.o1;
import g4.v2;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class h implements n0 {

    /* renamed from: a */
    public final /* synthetic */ CollapsingToolbarLayout f25970a;

    public h(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.f25970a = collapsingToolbarLayout;
    }

    @Override // g4.n0
    public v2 a(View view, v2 v2Var) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.f25970a;
        collapsingToolbarLayout.getClass();
        WeakHashMap weakHashMap = o1.f235921a;
        v2 v2Var2 = x0.b(collapsingToolbarLayout) ? v2Var : null;
        if (!f4.c.a(collapsingToolbarLayout.C, v2Var2)) {
            collapsingToolbarLayout.C = v2Var2;
            collapsingToolbarLayout.requestLayout();
        }
        return v2Var.f235962a.c();
    }
}

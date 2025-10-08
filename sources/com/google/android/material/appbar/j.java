package com.google.android.material.appbar;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import g4.o1;
import g4.v2;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class j implements g {

    /* renamed from: a */
    public final /* synthetic */ CollapsingToolbarLayout f25972a;

    public j(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.f25972a = collapsingToolbarLayout;
    }

    @Override // com.google.android.material.appbar.e
    public void a(AppBarLayout appBarLayout, int i16) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.f25972a;
        collapsingToolbarLayout.B = i16;
        v2 v2Var = collapsingToolbarLayout.C;
        int iE = v2Var != null ? v2Var.e() : 0;
        int childCount = collapsingToolbarLayout.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = collapsingToolbarLayout.getChildAt(i17);
            CollapsingToolbarLayout.LayoutParams layoutParams = (CollapsingToolbarLayout.LayoutParams) childAt.getLayoutParams();
            l lVarB = CollapsingToolbarLayout.b(childAt);
            int i18 = layoutParams.f25951a;
            if (i18 == 1) {
                lVarB.a(a4.a.b(-i16, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.b(childAt).f25977b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((CollapsingToolbarLayout.LayoutParams) childAt.getLayoutParams())).bottomMargin));
            } else if (i18 == 2) {
                lVarB.a(Math.round((-i16) * layoutParams.f25952b));
            }
        }
        collapsingToolbarLayout.d();
        if (collapsingToolbarLayout.f25945u != null && iE > 0) {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(collapsingToolbarLayout);
        }
        int height = collapsingToolbarLayout.getHeight();
        WeakHashMap weakHashMap2 = o1.f235921a;
        collapsingToolbarLayout.f25941q.m(Math.abs(i16) / ((height - x0.d(collapsingToolbarLayout)) - iE));
    }
}

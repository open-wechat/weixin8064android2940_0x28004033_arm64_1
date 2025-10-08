package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class n5 implements com.google.android.material.appbar.g {

    /* renamed from: a */
    public final /* synthetic */ u5 f112589a;

    /* renamed from: b */
    public final /* synthetic */ AppBarLayout f112590b;

    public n5(u5 u5Var, AppBarLayout appBarLayout) {
        this.f112589a = u5Var;
        this.f112590b = appBarLayout;
    }

    @Override // com.google.android.material.appbar.e
    public final void a(AppBarLayout appBarLayout, int i16) {
        int height = appBarLayout.getHeight() * (-1);
        u5 u5Var = this.f112589a;
        if (i16 == height && u5Var.X != 1) {
            u5Var.W = false;
            u5Var.X = 0;
            View view = u5Var.R;
            if (view == null) {
                return;
            }
            view.setBackground(null);
            return;
        }
        if (i16 != 0 || u5Var.X == 2) {
            return;
        }
        u5Var.W = true;
        u5Var.X = 0;
        View view2 = u5Var.R;
        if (view2 == null) {
            return;
        }
        view2.setBackground(this.f112590b.getContext().getResources().getDrawable(R.drawable.a80));
    }
}

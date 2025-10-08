package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.s9;
import com.tencent.mm.ui.wj;
import qb2.nc;

/* loaded from: classes.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110695d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(w7 w7Var) {
        super(0);
        this.f110695d = w7Var;
    }

    @Override // di5.a
    public Object invoke() {
        s9 s9Var;
        ViewGroup viewGroup;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        int iA = (k0Var == null || (s9Var = (s9) k0Var.getPlugin(s9.class)) == null || (viewGroup = s9Var.f3734d) == null) ? 0 : wj.a(viewGroup);
        w7 w7Var = this.f110695d;
        View view = w7Var.f111040w;
        if (view != null) {
            wj.e(view, 0);
            int height = view.getHeight() + wj.a(view) + wj.b(view) + view.getPaddingBottom() + view.getPaddingTop() + w7Var.H;
            int i16 = iA - height;
            int iF = (i16 >= 0 ? i16 : 0) + is4.a.f(w7Var.getContext(), R.dimen.f36506cn);
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "[adjustPostBottomMargin] navigationBarHeight:" + w7Var.H + ", postHeight:" + height + ", targetMargin:" + iF, null);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = iF;
                marginLayoutParams = marginLayoutParams2;
            }
            view.setLayoutParams(marginLayoutParams);
        }
        return oh5.f0.f319900a;
    }
}

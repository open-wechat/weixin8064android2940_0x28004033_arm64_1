package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.s9;
import qb2.nc;

/* loaded from: classes.dex */
public final class j6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(w7 w7Var) {
        super(0);
        this.f110711d = w7Var;
    }

    @Override // di5.a
    public Object invoke() {
        s9 s9Var;
        ViewGroup viewGroup;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        int width = (k0Var == null || (s9Var = (s9) k0Var.getPlugin(s9.class)) == null || (viewGroup = s9Var.f3734d) == null) ? 0 : viewGroup.getWidth();
        w7 w7Var = this.f110711d;
        View viewFindViewById = w7Var.getRootView().findViewById(R.id.f41294fg3);
        int width2 = viewFindViewById.getWidth();
        int dimension = 2;
        if (js4.e.f284028g <= 1.0f) {
            int i16 = width2 - width;
            dimension = ((i16 >= 0 ? i16 : 0) / 2) + ((int) w7Var.getContext().getResources().getDimension(R.dimen.f36490c9));
        }
        viewFindViewById.setPadding(dimension, viewFindViewById.getPaddingTop(), dimension, viewFindViewById.getPaddingBottom());
        return oh5.f0.f319900a;
    }
}

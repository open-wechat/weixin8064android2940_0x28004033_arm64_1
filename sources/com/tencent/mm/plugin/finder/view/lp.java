package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class lp implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f124590d;

    public lp(View view) {
        this.f124590d = view;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            View view = this.f124590d;
            g4Var.d(162, view.getContext().getResources().getColor(R.color.f35373ac), view.getContext().getResources().getString(R.string.f0o));
        }
    }
}

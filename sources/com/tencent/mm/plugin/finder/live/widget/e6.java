package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class e6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f111657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f111658e;

    public e6(v6 v6Var, View view) {
        this.f111657d = v6Var;
        this.f111658e = view;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            int i16 = this.f111657d.L;
            View view = this.f111658e;
            g4Var.d(i16, view.getContext().getResources().getColor(R.color.f35373ac), view.getContext().getResources().getString(R.string.f47737ef5));
        }
    }
}

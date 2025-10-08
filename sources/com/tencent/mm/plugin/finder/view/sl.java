package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class sl implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f125021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f125022e;

    public sl(View view, String str) {
        this.f125021d = view;
        this.f125022e = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            g4Var.d(1000, this.f125021d.getContext().getResources().getColor(R.color.f35373ac), this.f125022e);
        }
    }
}

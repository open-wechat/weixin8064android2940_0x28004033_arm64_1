package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class gu implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ku f111931d;

    public gu(ku kuVar) {
        this.f111931d = kuVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            ku kuVar = this.f111931d;
            g4Var.f(1, kuVar.f111732d.getResources().getString(R.string.f47652e62));
            g4Var.f(2, kuVar.f111732d.getResources().getString(R.string.f47651e61));
        }
    }
}

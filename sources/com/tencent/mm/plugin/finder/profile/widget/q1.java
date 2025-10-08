package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class q1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f117825d;

    public q1(s1 s1Var) {
        this.f117825d = s1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            s1 s1Var = this.f117825d;
            g4Var.d(4, s1Var.f117849b.getResources().getColor(R.color.f35373ac), s1Var.f117849b.getResources().getString(R.string.f47617e22));
        }
    }
}

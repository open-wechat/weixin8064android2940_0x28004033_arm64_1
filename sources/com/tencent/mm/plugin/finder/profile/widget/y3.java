package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class y3 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f117950d;

    public y3(b4 b4Var) {
        this.f117950d = b4Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            b4 b4Var = this.f117950d;
            g4Var.d(0, b4Var.f117629b.getResources().getColor(R.color.f36152wd), b4Var.f117629b.getResources().getString(R.string.f47598e03));
        }
    }
}

package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class i3 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f117727d;

    public i3(n3 n3Var) {
        this.f117727d = n3Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            n3 n3Var = this.f117727d;
            g4Var.d(1, n3Var.f117776f.getResources().getColor(R.color.f35373ac), n3Var.f117776f.getResources().getString(R.string.nez));
        }
    }
}

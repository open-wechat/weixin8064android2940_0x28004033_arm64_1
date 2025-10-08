package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class s6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117315d;

    public s6(lb lbVar) {
        this.f117315d = lbVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            lb lbVar = this.f117315d;
            g4Var.d(10021, lbVar.getResources().getColor(R.color.f35373ac), lbVar.getResources().getString(R.string.f47219cn4));
        }
    }
}

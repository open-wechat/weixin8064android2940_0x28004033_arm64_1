package com.tencent.mm.plugin.profile.ui.tab;

import com.tencent.mm.R;
import tw4.o4;

/* loaded from: classes13.dex */
public final class q implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f145313d;

    public q(u uVar) {
        this.f145313d = uVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            u uVar = this.f145313d;
            g4Var.d(4, uVar.f145356m.getResources().getColor(R.color.f35373ac), uVar.f145356m.getResources().getString(R.string.f47617e22));
        }
    }
}

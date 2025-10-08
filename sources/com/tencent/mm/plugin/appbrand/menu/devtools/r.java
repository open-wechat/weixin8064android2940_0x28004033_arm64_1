package com.tencent.mm.plugin.appbrand.menu.devtools;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public final class r implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f80962d;

    public r(boolean z16) {
        this.f80962d = z16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.a(0, R.string.eqq);
        if (this.f80962d) {
            g4Var.a(1, R.string.ehg);
            g4Var.a(2, R.string.dnl);
        }
    }
}

package com.tencent.mm.plugin.appbrand.menu.devtools;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.page.h7;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public final class c implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f80930d;

    public c(h7 h7Var) {
        this.f80930d = h7Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.a(1, R.string.gmx);
        if (AppBrandRuntimeWCAccessible.c(this.f80930d)) {
            g4Var.a(2, R.string.gth);
        }
    }
}

package com.tencent.mm.plugin.appbrand.menu.devtools;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public final class t implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f80967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f80968e;

    public t(boolean z16, int i16) {
        this.f80967d = z16;
        this.f80968e = i16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (this.f80967d) {
            int i16 = this.f80968e;
            if (i16 == 1) {
                g4Var.a(4, R.string.f46010du0);
                g4Var.a(5, R.string.duc);
            } else if (i16 == 2) {
                g4Var.a(6, R.string.dxv);
            }
        }
        g4Var.a(3, R.string.ehf);
    }
}

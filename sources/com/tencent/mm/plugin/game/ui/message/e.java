package com.tencent.mm.plugin.game.ui.message;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes9.dex */
public class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f133097d;

    public e(l lVar) {
        this.f133097d = lVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        if (this.f133097d.f133131d.f133050r == 0) {
            g4Var.a(0, R.string.flb);
        } else {
            g4Var.a(1, R.string.fop);
            g4Var.a(2, R.string.fld);
        }
    }
}

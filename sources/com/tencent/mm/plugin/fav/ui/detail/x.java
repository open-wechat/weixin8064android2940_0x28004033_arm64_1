package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import com.tencent.mm.vfs.w6;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class x implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f95208d;

    public x(c0 c0Var) {
        this.f95208d = c0Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        c0 c0Var = this.f95208d;
        boolean z16 = c0Var.f95105d;
        boolean z17 = c0Var.f95106e;
        FavoriteFileDetailUI favoriteFileDetailUI = c0Var.f95108g;
        if (z16 && !favoriteFileDetailUI.I.b(favoriteFileDetailUI.G) && favoriteFileDetailUI.G.O1 == 0) {
            int i16 = c0Var.f95107f;
            if (i16 == 8) {
                g4Var.f(0, favoriteFileDetailUI.getString(R.string.ccw));
                if (favoriteFileDetailUI.V != null) {
                    g4Var.f(5, favoriteFileDetailUI.getString(R.string.c0w));
                }
                String strO = w6.o(vz1.o1.x(favoriteFileDetailUI.G));
                if (((mx2.i) bv4.n0.c(mx2.i.class)).of() && favoriteFileDetailUI.T != null && AbsHandOffFile.Companion.a(strO)) {
                    g4Var.f(6, favoriteFileDetailUI.getString(R.string.cff));
                }
            } else if (i16 == 15 || i16 == 4) {
                g4Var.f(0, favoriteFileDetailUI.getString(R.string.ccw));
                g4Var.f(4, favoriteFileDetailUI.getString(R.string.i8d));
            } else {
                g4Var.f(0, favoriteFileDetailUI.getString(R.string.ccw));
                if (z17 && favoriteFileDetailUI.F.D0()) {
                    g4Var.f(1, favoriteFileDetailUI.getString(R.string.cbx));
                }
            }
            if (FavoriteFileDetailUI.W6(favoriteFileDetailUI.G)) {
                g4Var.f(7, favoriteFileDetailUI.getString(R.string.dt7));
            }
        }
        if (z17) {
            g4Var.f(3, favoriteFileDetailUI.getString(R.string.f47136ca4));
            g4Var.f(2, favoriteFileDetailUI.getContext().getString(R.string.f46338t0));
        }
    }
}

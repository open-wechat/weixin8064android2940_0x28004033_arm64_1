package com.tencent.mm.plugin.fts.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.widget.FTSActionBarSearchView;

/* loaded from: classes9.dex */
public class i0 implements com.tencent.mm.plugin.fts.ui.widget.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FTSBaseMainUI f129775a;

    public i0(FTSBaseMainUI fTSBaseMainUI) {
        this.f129775a = fTSBaseMainUI;
    }

    @Override // com.tencent.mm.plugin.fts.ui.widget.i0
    public void a(String str, String str2) {
        FTSBaseMainUI fTSBaseMainUI = this.f129775a;
        fTSBaseMainUI.f129583t1 = str2;
        fTSBaseMainUI.Y = true;
        fTSBaseMainUI.f129587x1.f129744r.f366853z = str2;
        fTSBaseMainUI.U.s(str2, true);
        FTSBaseMainUI.i7(fTSBaseMainUI, str2);
    }

    @Override // com.tencent.mm.plugin.fts.ui.widget.i0
    public void b(String str) {
        FTSBaseMainUI fTSBaseMainUI = this.f129775a;
        fTSBaseMainUI.f129583t1 = str;
        fTSBaseMainUI.Y = true;
        fTSBaseMainUI.U.s(str, true);
    }

    @Override // com.tencent.mm.plugin.fts.ui.widget.i0
    public void c(boolean z16, boolean z17, String str) {
        FTSBaseMainUI fTSBaseMainUI = this.f129775a;
        fTSBaseMainUI.U.s(str, false);
        FTSBaseMainUI.i7(fTSBaseMainUI, str);
        if (z16) {
            return;
        }
        if (z17) {
            fTSBaseMainUI.e7(fTSBaseMainUI.getString(R.string.fh9));
        } else {
            fTSBaseMainUI.e7(fTSBaseMainUI.getString(R.string.fh_));
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.widget.i0
    public void d() {
        FTSBaseMainUI fTSBaseMainUI = this.f129775a;
        com.tencent.mm.ui.tools.v2 v2Var = fTSBaseMainUI.U.f197215h;
        if (v2Var != null) {
            if (v2Var instanceof com.tencent.mm.plugin.fts.ui.widget.n) {
                ((com.tencent.mm.plugin.fts.ui.widget.n) v2Var).setCursorVisible(false);
            } else if (v2Var instanceof FTSActionBarSearchView) {
                ((FTSActionBarSearchView) v2Var).setCursorVisible(false);
            }
        }
        fTSBaseMainUI.f129587x1.f129744r.f366852y = 1;
        if (!e3.f()) {
            fTSBaseMainUI.k7();
        }
        fTSBaseMainUI.U.q(fTSBaseMainUI.getContext().getString(R.string.fh7));
    }
}

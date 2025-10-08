package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;

/* loaded from: classes.dex */
public final class v2 implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w2 f163257a;

    public v2(w2 w2Var) {
        this.f163257a = w2Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public final void onResult(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderTeenModeContentManageUIC", "selectBirth: select new date, year=" + i16 + ", month=" + i17, null);
            w2 w2Var = this.f163257a;
            w2Var.f163269e = i17;
            w2Var.f163268d = i16;
            w2Var.f163272h.set(1, Integer.valueOf(i17));
            w2Var.f163272h.set(0, Integer.valueOf(i16));
            w2Var.B3();
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.r.f11603a.e(i16, i17, w2Var.f163270f);
            ((FinderTeenModeLimitVM) ((yp2.c) d05.u.f207372a.e(pp2.f5.class).c(yp2.c.class))).K3(w2Var.f163272h, "selectBirth");
        }
    }
}

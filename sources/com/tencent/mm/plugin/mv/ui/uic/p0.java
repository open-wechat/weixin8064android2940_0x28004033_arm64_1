package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f142536d;

    public p0(t0 t0Var) {
        this.f142536d = t0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        t0 t0Var = this.f142536d;
        g4Var.j(1201, t0Var.getContext().getString(R.string.bnp), R.raw.bottomsheet_icon_star, t0Var.getContext().getResources().getColor(R.color.f35342m), false);
        g4Var.j(TXLiteAVCode.WARNING_SPEAKER_DEVICE_EMPTY, t0Var.getContext().getString(R.string.bnq), R.raw.bottomsheet_icon_star, t0Var.getContext().getResources().getColor(R.color.f35342m), false);
    }
}

package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.R;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes13.dex */
public class o0 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProductUI f150265d;

    public o0(ProductUI productUI) {
        this.f150265d = productUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        ProductUI productUI = this.f150265d;
        if (!z16) {
            if (!productUI.L && !com.tencent.mm.sdk.platformtools.l2.a()) {
                ProductUI productUI2 = this.f150265d;
                productUI2.L = true;
                tw4.e1.B(productUI2, productUI2.getString(R.string.fs_), productUI.getString(R.string.f46545yv), productUI.getString(R.string.g6z), productUI.getString(R.string.f46319sg), false, new g0(this), null);
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.scanner.ProductUI", "getLocation fail", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.ProductUI", "getLocation suc", null);
        if (productUI.f149974r != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.ProductUI", "do getActionInfoScene, lng=" + f16 + ", lat=" + f17, null);
            rg0.j1.d().g(new com.tencent.mm.plugin.scanner.model.h0(productUI.D, com.tencent.mm.plugin.scanner.model.s0.a(productUI.f149974r.f254886a), productUI.f149979w, productUI.E, (double) f16, (double) f17));
        }
        ru0.e eVar = productUI.f149963J;
        if (eVar != null) {
            ((ru0.p) eVar).k(productUI.M);
        }
        if (!productUI.K) {
            productUI.K = true;
            ((i50.u) ((j50.x) bv4.n0.c(j50.x.class))).aa(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, f16, f17, (int) d17);
        }
        return false;
    }
}

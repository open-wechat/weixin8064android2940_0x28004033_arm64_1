package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import tq4.of;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f85965d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(j0 j0Var) {
        super(0);
        this.f85965d = j0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = false;
        if ("wxca8d4b8e8feedc2a".equals(this.f85965d.f85925a.f70470m)) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_we_shop_halfscreen_drag_height_max, (!of.f366644d || com.tencent.mm.sdk.platformtools.z.f182623h > 671104511) ? 0 : 1) == 1) {
                z16 = true;
            }
        }
        return Boolean.valueOf(z16);
    }
}

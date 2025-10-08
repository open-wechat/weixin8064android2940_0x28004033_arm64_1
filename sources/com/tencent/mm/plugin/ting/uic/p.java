package com.tencent.mm.plugin.ting.uic;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final p f164822d = new p();

    public p() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_ting_disable_not_replace_live_floatball, 0);
        m2.j("MicroMsg.TingFloatBallAnimationUIC", "tingConfig disableNotReplacedFinderLiveFloat: " + iSa, null);
        return Boolean.valueOf(iSa == 1);
    }
}

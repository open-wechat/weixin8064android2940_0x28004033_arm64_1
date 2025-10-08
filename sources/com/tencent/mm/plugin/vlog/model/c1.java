package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f165503d = new c1();

    public c1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_tav_mux_min_time, 800);
        m2.j("MicroMsg.VideoCompositionExptConfig", "getMuxMiniDuration: " + iSa, null);
        return Integer.valueOf(iSa);
    }
}

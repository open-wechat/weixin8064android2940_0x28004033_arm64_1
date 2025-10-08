package com.tencent.mm.ui;

/* loaded from: classes.dex */
public final class h7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h7 f195628d = new h7();

    public h7() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_is_search_top_bar_style, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HomeUISearchEntranceHelper", "isTopBarStyle expt val:" + iSa, null);
        return Boolean.valueOf(iSa == 1);
    }
}

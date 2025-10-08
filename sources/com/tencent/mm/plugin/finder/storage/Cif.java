package com.tencent.mm.plugin.finder.storage;

/* renamed from: com.tencent.mm.plugin.finder.storage.if, reason: invalid class name */
/* loaded from: classes6.dex */
public final class Cif extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final Cif f119824d = new Cif();

    public Cif() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u5207\u6362\u5355Tab", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_more_tab_enable, false, 2, null);
        aVar.a("FINDER_TAB_STYLE_CONFIG", ph5.c0.i(1, 2), ph5.c0.i("\u5207\u6362\u591atab", "\u5207\u6362\u5355tab"));
        return aVar;
    }
}

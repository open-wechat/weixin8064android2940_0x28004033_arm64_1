package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class mw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final mw f120059d = new mw();

    public mw() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(99999, "\u89c6\u9891\u53f7\u64ad\u653e\u5668\u753b\u8d28\u589e\u5f3aLevelOrder\u9608\u503c", null);
        o32.g.d(aVar, iw1.d0.clicfg_channel_sharpen_level_order_android, false, 2, null);
        aVar.a("LEVELORDER_RENDERER_SHARPEN", new ArrayList(ph5.c0.i(0, 100, 200, 300, 99999)), ph5.c0.i("0", "100", "200", "300", "99999"));
        return aVar;
    }
}

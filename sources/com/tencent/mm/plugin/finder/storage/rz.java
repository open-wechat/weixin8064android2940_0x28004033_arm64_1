package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class rz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final rz f120364d = new rz();

    public rz() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(259200000, "3\u5929\u8d85\u65f6\u9608\u503c", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_3_day_threshold, false, 2, null);
        aVar.a("THREE_DAY_THRESHOLD", new ArrayList(ph5.c0.i(259200000, 30000, 180000)), ph5.c0.i("3\u5929", "30 \u79d2", "3 \u5206\u949f"));
        return aVar;
    }
}

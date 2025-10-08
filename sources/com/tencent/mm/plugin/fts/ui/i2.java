package com.tencent.mm.plugin.fts.ui;

import com.tencent.mm.repairer.config.search.RepairerConfigNativeGlobalSearchTeach;

/* loaded from: classes3.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i2 f129779d = new i2();

    public i2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = qy1.d.g().c(new RepairerConfigNativeGlobalSearchTeach()) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("FTSMainUI", "isNativeTeach: " + z16, null);
        return Boolean.valueOf(z16);
    }
}

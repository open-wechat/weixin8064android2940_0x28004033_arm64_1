package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final o3 f120126d = new o3();

    public o3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.sdk.platformtools.r4.G().putBoolean("clicfg_matrix_settings_entrance", ((Number) obj).intValue() > 0);
        return oh5.f0.f319900a;
    }
}

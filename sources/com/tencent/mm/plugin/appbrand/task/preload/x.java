package com.tencent.mm.plugin.appbrand.task.preload;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public abstract class x {

    /* renamed from: a */
    public static final w f83949a = new w();

    public static final boolean a() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return vs4.c.a() && r4.H("__appbrand__preload__interval__limiter__").getBoolean("__key_test_disable__", false);
    }
}

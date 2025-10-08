package com.tencent.mm.plugin.appbrand.v8_snapshot;

import java.util.Random;

/* loaded from: classes.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i3 f85487d = new i3();

    public i3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean z16 = true;
        if (!vs4.c.a() && 1 != new Random().nextInt(100)) {
            z16 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", "shouldReportNormalAction: " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}

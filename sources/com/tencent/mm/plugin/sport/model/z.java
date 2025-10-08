package com.tencent.mm.plugin.sport.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.z2;

/* loaded from: classes14.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f161938a = new z();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f161939b = oh5.h.a(y.f161937d);

    /* renamed from: c, reason: collision with root package name */
    public static final String f161940c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f161941d;

    static {
        StringBuilder sb6 = new StringBuilder();
        String str = z2.f184811a;
        sb6.append(str);
        sb6.append("stepcounter.cfg");
        f161940c = sb6.toString();
        f161941d = str + "PUSH_stepcounter.cfg";
    }

    public final long a(String key, long j16) {
        kotlin.jvm.internal.o.g(key, "key");
        return c().p(key, j16);
    }

    public final x b() {
        String strT = c().t("KEY_STEP_DETAIL_INFO", "");
        x xVar = new x();
        kotlin.jvm.internal.o.d(strT);
        xVar.a(strT);
        m2.j("MicroMsg.Sport.SportKvStorage", "getSportDetailInfo detailInfo:".concat(strT), null);
        return xVar;
    }

    public final r4 c() {
        return (r4) ((oh5.n) f161939b).getValue();
    }

    public final void d(String key, long j16) {
        kotlin.jvm.internal.o.g(key, "key");
        c().y(key, j16);
    }

    public final void e(String key, String value) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        c().A(key, value);
    }
}

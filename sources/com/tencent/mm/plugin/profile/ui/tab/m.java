package com.tencent.mm.plugin.profile.ui.tab;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes13.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f145284a = new m();

    /* renamed from: b, reason: collision with root package name */
    public static final com.tencent.wechat.iam.biz.e0 f145285b = com.tencent.wechat.iam.biz.e0.f203004b;

    static {
        kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        new ConcurrentHashMap();
        new AtomicBoolean(false);
        new AtomicBoolean(false);
    }

    public final void a(int i16) {
        f145285b.b(i16);
    }

    public final String b() {
        bu0.v0 v0Var = bu0.v0.f17957a;
        String str = bu0.v0.f17959c;
        if (str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("BizProfileDataUtil", "getPersonalCenterBiz failed", null);
        }
        return str;
    }
}

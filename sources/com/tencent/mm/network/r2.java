package com.tencent.mm.network;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f67993a;

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f67994b;

    static {
        new p2(null);
        f67993a = new AtomicInteger(0);
        f67994b = oh5.h.b(oh5.i.f319903d, o2.f67979d);
    }

    public final void a(String reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ((nt0.y1) ((sg0.r) bv4.n0.c(sg0.r.class))).getClass();
        String str = nt0.b2.X() ? "https://www.wechat.com/netcheck" : "https://weixin.qq.com/netcheck";
        com.tencent.mm.sdk.platformtools.m2.j("MMNetCheck", "reason:" + reason + ", url:" + str + ", timeout:10", null);
        AtomicInteger atomicInteger = f67993a;
        if (atomicInteger.get() < 5) {
            ((rd5.t0) rd5.t0.f344539d).g(new q2(str, 10, reason));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MMNetCheck", "too many http check is running, count:" + atomicInteger.get(), null);
    }
}

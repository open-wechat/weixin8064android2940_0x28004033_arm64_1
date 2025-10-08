package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.util.HashMap;

/* loaded from: classes6.dex */
public final class x2 {

    /* renamed from: a, reason: collision with root package name */
    public static final x2 f89097a = new x2();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f89098b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f89099c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f89100d = new HashMap();

    public static void b(x2 x2Var, long j16, boolean z16, long j17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            j17 = 0;
        }
        x2Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).k(new r2(j16, z16), j17, "MicroMsg.WebPrefetcherCallbackManager");
    }

    public final void a(long j16, String url, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        ((rd5.t0) rd5.t0.f344539d).h(new q2(j16, i16, url), "MicroMsg.WebPrefetcherCallbackManager");
    }
}

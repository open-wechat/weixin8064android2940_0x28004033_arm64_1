package com.tencent.mm.plugin.appbrand.ipc;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f73989a;

    public static void a() {
        if (!x3.e()) {
            ((rd5.t0) rd5.t0.f344539d).B(new f$$a());
        } else {
            if (!f73989a) {
                com.tencent.mm.ipcinvoker.d0.b(a3.f181961b, g.INSTANCE);
                f73989a = true;
            }
            com.tencent.mm.ipcinvoker.i0.a(a3.f181961b);
        }
    }
}

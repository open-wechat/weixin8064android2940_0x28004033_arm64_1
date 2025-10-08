package com.tencent.mm.modelbase;

import android.os.HandlerThread;

/* loaded from: classes10.dex */
public final class n2 {

    /* renamed from: c, reason: collision with root package name */
    public static boolean f66617c;

    /* renamed from: a, reason: collision with root package name */
    public static final n2 f66615a = new n2();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f66616b = oh5.h.a(m2.f66601d);

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f66618d = oh5.h.a(l2.f66591d);

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f66619e = oh5.h.a(k2.f66571d);

    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewInitThread", "quit() called hasNewHandlerThread:" + f66617c, null);
        if (f66617c) {
            ((HandlerThread) ((oh5.n) f66618d).getValue()).quit();
        }
    }
}

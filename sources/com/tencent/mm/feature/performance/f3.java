package com.tencent.mm.feature.performance;

import android.os.Handler;

/* loaded from: classes11.dex */
public final class f3 {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f63626b = true;

    /* renamed from: a, reason: collision with root package name */
    public static final f3 f63625a = new f3();

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f63627c = oh5.h.a(d3.f63609d);

    /* renamed from: d, reason: collision with root package name */
    public static final Runnable f63628d = new e3();

    public final void a(boolean z16) {
        if (nl.k.P.k(String.valueOf(-1L)) * 1000 > 0) {
            f63626b = !z16;
            Handler handler = (Handler) ((oh5.n) f63627c).getValue();
            Runnable runnable = f63628d;
            handler.removeCallbacks(runnable);
            ((e3) runnable).run();
        }
    }
}

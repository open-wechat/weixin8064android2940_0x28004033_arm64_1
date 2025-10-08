package com.tencent.mm.ipcinvoker;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes6.dex */
public class w0 {

    /* renamed from: c, reason: collision with root package name */
    public static volatile w0 f64409c;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f64410a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f64411b;

    public w0() {
        r0 r0Var = r0.f64395b;
        this.f64410a = new Handler(r0.f64397d.getLooper());
        this.f64411b = new Handler(Looper.getMainLooper());
    }

    public static w0 a() {
        if (f64409c == null) {
            synchronized (w0.class) {
                if (f64409c == null) {
                    f64409c = new w0();
                }
            }
        }
        return f64409c;
    }

    public static boolean b(Runnable runnable) {
        return a().f64410a.post(runnable);
    }

    public static boolean c(boolean z16, Runnable runnable) {
        return z16 ? a().f64411b.post(runnable) : a().f64410a.post(runnable);
    }

    public static boolean d(Runnable runnable, long j16) {
        return a().f64410a.postDelayed(runnable, j16);
    }
}

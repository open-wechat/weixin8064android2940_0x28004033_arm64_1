package com.tencent.mm.plugin.magicbrush;

import android.os.Looper;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class x4 implements k23.f {

    /* renamed from: a, reason: collision with root package name */
    public final long f139436a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f139437b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f139438c;

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f139439d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f139440e;

    public x4(y4 y4Var, long j16, j23.e0 magicBrush) {
        kotlin.jvm.internal.o.g(magicBrush, "magicBrush");
        this.f139436a = j16;
        this.f139438c = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f139437b = new WeakReference(magicBrush);
        this.f139439d = new u4(this);
        this.f139440e = new v4(this);
    }
}

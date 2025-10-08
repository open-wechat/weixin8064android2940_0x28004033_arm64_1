package com.tencent.mm.booter;

import android.content.Intent;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class b1 {

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicInteger f60396c = new AtomicInteger();

    /* renamed from: a, reason: collision with root package name */
    public final int f60397a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f60398b;

    public b1(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        this.f60397a = f60396c.getAndIncrement();
        this.f60398b = intent;
    }
}

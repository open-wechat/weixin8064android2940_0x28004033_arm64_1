package com.tencent.mm.booter;

import android.content.Intent;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f60498f = new AtomicInteger();

    /* renamed from: a, reason: collision with root package name */
    public final int f60499a;

    /* renamed from: b, reason: collision with root package name */
    public final String f60500b;

    /* renamed from: c, reason: collision with root package name */
    public final Intent f60501c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f60502d;

    /* renamed from: e, reason: collision with root package name */
    public final Intent f60503e;

    public l0(String processName, Intent serviceIntent, boolean z16, Intent processServiceIntent) {
        kotlin.jvm.internal.o.g(processName, "processName");
        kotlin.jvm.internal.o.g(serviceIntent, "serviceIntent");
        kotlin.jvm.internal.o.g(processServiceIntent, "processServiceIntent");
        this.f60499a = f60498f.getAndIncrement();
        this.f60500b = processName;
        this.f60501c = serviceIntent;
        this.f60502d = z16;
        this.f60503e = processServiceIntent;
    }
}

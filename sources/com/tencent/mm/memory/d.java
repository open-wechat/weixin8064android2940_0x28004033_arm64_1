package com.tencent.mm.memory;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes11.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public final Queue f64949a = new ConcurrentLinkedQueue();

    /* renamed from: b, reason: collision with root package name */
    public final Object f64950b;

    public d(Object obj) {
        this.f64950b = obj;
    }
}

package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f146270c = oh5.h.a(r.f146249d);

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f146271a;

    /* renamed from: b, reason: collision with root package name */
    public final LifecycleScope f146272b;

    public v(WeakReference detailUIRef, LifecycleScope scope) {
        kotlin.jvm.internal.o.g(detailUIRef, "detailUIRef");
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f146271a = detailUIRef;
        this.f146272b = scope;
    }
}

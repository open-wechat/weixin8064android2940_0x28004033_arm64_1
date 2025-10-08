package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes3.dex */
public final class j4 implements AutoCloseable {

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f85240d;

    /* renamed from: e, reason: collision with root package name */
    public final long f85241e;

    public j4(ht4.i0 i0Var, long j16, kotlin.jvm.internal.i iVar) {
        this.f85240d = i0Var;
        this.f85241e = j16;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f85240d.h(this.f85241e);
    }
}

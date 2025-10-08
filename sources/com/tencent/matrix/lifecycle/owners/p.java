package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p f34178d = new p();

    public p() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(ForegroundServiceLifecycleOwner.INSTANCE.hasForegroundService());
    }
}

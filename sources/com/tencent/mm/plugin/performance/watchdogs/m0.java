package com.tencent.mm.plugin.performance.watchdogs;

import c70.s3;
import com.tencent.matrix.util.MemInfo;
import com.tencent.matrix.util.NativeMemInfo;

/* loaded from: classes11.dex */
public final class m0 extends l0 {

    /* renamed from: c, reason: collision with root package name */
    public static final m0 f144296c = new m0();

    @Override // com.tencent.mm.plugin.performance.watchdogs.o0
    public String c() {
        return "native_heap";
    }

    @Override // com.tencent.mm.plugin.performance.watchdogs.o0
    public int d() {
        return 300;
    }

    @Override // com.tencent.mm.plugin.performance.watchdogs.l0
    public boolean i(s3 info) {
        kotlin.jvm.internal.o.g(info, "info");
        long j16 = info.f19893n;
        return 2147483649L <= j16 && j16 < 500000000001L;
    }

    @Override // com.tencent.mm.plugin.performance.watchdogs.l0
    public boolean j(MemInfo memInfo) {
        NativeMemInfo nativeMemInfo;
        return ((memInfo == null || (nativeMemInfo = memInfo.f34513h) == null) ? 0L : nativeMemInfo.f34520f) > 2147483648L;
    }

    @Override // com.tencent.mm.plugin.performance.watchdogs.l0
    public void k(s3 info) {
        kotlin.jvm.internal.o.g(info, "info");
        g(info.f19893n);
    }

    @Override // com.tencent.mm.plugin.performance.watchdogs.l0
    public void l(MemInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        NativeMemInfo nativeMemInfo = info.f34513h;
        kotlin.jvm.internal.o.d(nativeMemInfo);
        g(nativeMemInfo.f34520f);
    }
}

package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class m extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(long j16) {
        super(4);
        this.f64775d = j16;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        MemInfo[] amsMemInfos = (MemInfo[]) obj3;
        MemInfo[] debugMemInfos = (MemInfo[]) obj4;
        kotlin.jvm.internal.o.g(amsMemInfos, "amsMemInfos");
        kotlin.jvm.internal.o.g(debugMemInfos, "debugMemInfos");
        k0 k0Var = k0.f64765a;
        m2.j("MicroMsg.monitor.AppBackgroundMemory", "Isolated XWeb is recycled or invalid", null);
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(long j16) {
        super(4);
        this.f64739d = j16;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        MemInfo[] amsMemInfos = (MemInfo[]) obj3;
        MemInfo[] debugMemInfos = (MemInfo[]) obj4;
        kotlin.jvm.internal.o.g(amsMemInfos, "amsMemInfos");
        kotlin.jvm.internal.o.g(debugMemInfos, "debugMemInfos");
        ((rd5.t0) rd5.t0.f344539d).p(new d0(this.f64739d, amsMemInfos, iIntValue));
        return oh5.f0.f319900a;
    }
}

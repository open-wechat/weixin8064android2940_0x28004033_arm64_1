package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class o extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(long j16) {
        super(4);
        this.f64780d = j16;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Number) obj).intValue();
        int iIntValue = ((Number) obj2).intValue();
        MemInfo[] amsMemInfos = (MemInfo[]) obj3;
        MemInfo[] debugMemInfos = (MemInfo[]) obj4;
        kotlin.jvm.internal.o.g(amsMemInfos, "amsMemInfos");
        kotlin.jvm.internal.o.g(debugMemInfos, "debugMemInfos");
        ((rd5.t0) rd5.t0.f344539d).p(new n(this.f64780d, debugMemInfos, iIntValue));
        return oh5.f0.f319900a;
    }
}

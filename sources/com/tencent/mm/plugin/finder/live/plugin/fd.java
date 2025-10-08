package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class fd extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f106622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f106623e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(long j16, Continuation continuation) {
        super(2);
        this.f106622d = j16;
        this.f106623e = continuation;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        long j16 = this.f106622d;
        Continuation continuation = this.f106623e;
        if (jLongValue2 != j16 || jLongValue < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayPluginEx", "updateWecoinBalance: requestId not match, requestId:" + jLongValue2 + ", wecoinBalanceRequestId:" + j16 + ",wecoinBalance:" + jLongValue, null);
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, 0L)));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, Long.valueOf(jLongValue))));
        }
        return oh5.f0.f319900a;
    }
}

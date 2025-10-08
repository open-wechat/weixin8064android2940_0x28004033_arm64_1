package com.tencent.mm.feature.performance.adpf;

import com.tencent.mm.feature.performance.adpf.IAdpfState;

/* loaded from: classes10.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.g f63482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(oh5.g gVar) {
        super(1);
        this.f63482d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue >= 0 && iIntValue < 101) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "battery level: %s", Integer.valueOf(iIntValue));
            oh5.g gVar = this.f63482d;
            return Boolean.valueOf(iIntValue > 30 ? ((IAdpfState.IMutableAdpfState) gVar.getValue()).turnOffSync() : ((IAdpfState.IMutableAdpfState) gVar.getValue()).turnOnSync());
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdpfFeatureService", "battery level err: " + iIntValue, null);
        return oh5.f0.f319900a;
    }
}

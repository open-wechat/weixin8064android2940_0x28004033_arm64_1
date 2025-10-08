package com.tencent.mm.feature.performance.adpf;

import com.tencent.mm.feature.performance.adpf.IAdpfState;

/* loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.g f63498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.g f63499e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(oh5.g gVar, oh5.g gVar2) {
        super(1);
        this.f63498d = gVar;
        this.f63499e = gVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (1 <= iIntValue && iIntValue < 1000) {
            ((IAdpfState.IMutableAdpfState) this.f63498d.getValue()).toggle(iIntValue > 430, new j0(iIntValue));
            return Boolean.valueOf(((IAdpfState.IMutableAdpfState) this.f63499e.getValue()).toggle(iIntValue > 450, new k0(iIntValue)));
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdpfFeatureService", "battery temp err: " + iIntValue, null);
        return oh5.f0.f319900a;
    }
}

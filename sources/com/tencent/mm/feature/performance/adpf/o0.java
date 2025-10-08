package com.tencent.mm.feature.performance.adpf;

import com.tencent.mm.feature.performance.adpf.IAdpfState;

/* loaded from: classes10.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.g f63510d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(oh5.g gVar) {
        super(1);
        this.f63510d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.g gVar = this.f63510d;
        if (zBooleanValue) {
            if (!((IAdpfState.IMutableAdpfState) gVar.getValue()).active()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "powerSaveMode on", null);
                ((IAdpfState.IMutableAdpfState) gVar.getValue()).turnOnSync();
            }
        } else if (((IAdpfState.IMutableAdpfState) gVar.getValue()).active()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "powerSaveMode off", null);
            ((IAdpfState.IMutableAdpfState) gVar.getValue()).turnOffSync();
        }
        return oh5.f0.f319900a;
    }
}

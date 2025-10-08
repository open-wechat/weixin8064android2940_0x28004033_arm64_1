package com.tencent.mm.feature.performance.adpf;

import com.tencent.mm.feature.performance.adpf.IAdpfState;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.g f63506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(oh5.g gVar) {
        super(1);
        this.f63506d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.g gVar = this.f63506d;
        if (zBooleanValue != ((IAdpfState.IMutableAdpfState) gVar.getValue()).active()) {
            ((IAdpfState.IMutableAdpfState) gVar.getValue()).toggle(zBooleanValue, m0.f63503d);
        }
        return oh5.f0.f319900a;
    }
}

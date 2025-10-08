package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201660d;

    public o(m0 m0Var) {
        this.f201660d = m0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Throwable {
        ((Number) obj).intValue();
        m0.e(this.f201660d, null, 0.0f, 0, 0, "continuousTransformTypeChanged", 15, null);
        return oh5.f0.f319900a;
    }
}

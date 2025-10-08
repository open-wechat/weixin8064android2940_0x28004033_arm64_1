package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.k52;

/* loaded from: classes3.dex */
public final class bx implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gx f111379d;

    public bx(gx gxVar) {
        this.f111379d = gxVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        k52 k52Var = (k52) obj;
        if (k52Var != null) {
            this.f111379d.Q3(k52Var);
        }
        return oh5.f0.f319900a;
    }
}

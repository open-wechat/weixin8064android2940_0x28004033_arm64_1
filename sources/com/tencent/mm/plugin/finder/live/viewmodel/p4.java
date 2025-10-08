package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.coroutines.Continuation;
import wq4.hu1;

/* loaded from: classes.dex */
public final class p4 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w4 f110872d;

    public p4(w4 w4Var) {
        this.f110872d = w4Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        hu1 hu1Var = (hu1) obj;
        if (!md2.k4.f304092a.T1(hu1Var)) {
            w4 w4Var = this.f110872d;
            if (w4Var.f111016n == null) {
                w4.N3(w4Var, hu1Var);
            } else {
                w4Var.V3(hu1Var);
                w4Var.X3();
            }
        }
        return oh5.f0.f319900a;
    }
}

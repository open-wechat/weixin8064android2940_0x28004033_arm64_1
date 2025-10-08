package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.coroutines.Continuation;
import wq4.hu1;
import wq4.ny2;

/* loaded from: classes.dex */
public final class r4 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w4 f110910d;

    public r4(w4 w4Var) {
        this.f110910d = w4Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        if (((ny2) obj) != null) {
            w4 w4Var = this.f110910d;
            if (w4Var.f111016n == null) {
                w4.N3(w4Var, (hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) w4Var.getStore().business(zd2.z0.class)).f444362f).getValue());
            } else {
                w4Var.V3((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) w4Var.getStore().business(zd2.z0.class)).f444362f).getValue());
                w4Var.X3();
            }
        }
        return oh5.f0.f319900a;
    }
}

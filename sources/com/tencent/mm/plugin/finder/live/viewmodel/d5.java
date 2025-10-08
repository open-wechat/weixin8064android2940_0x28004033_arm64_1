package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.coroutines.Continuation;
import wq4.hu1;
import wq4.ny2;
import wq4.sx2;

/* loaded from: classes.dex */
public final class d5 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i5 f110585d;

    public d5(i5 i5Var) {
        this.f110585d = i5Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        sx2 sx2Var;
        ny2 ny2Var = (ny2) obj;
        md2.k4 k4Var = md2.k4.f304092a;
        i5 i5Var = this.f110585d;
        if (k4Var.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) i5Var.business(zd2.z0.class)).f444362f).getValue())) {
            ((kotlinx.coroutines.flow.g3) ((zd2.z0) i5Var.business(zd2.z0.class)).f444370q).i((ny2Var == null || (sx2Var = (sx2) ny2Var.getCustom(3)) == null) ? null : sx2Var.getString(0));
        }
        return oh5.f0.f319900a;
    }
}

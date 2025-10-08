package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ia implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ka f106982d;

    public ia(ka kaVar) {
        this.f106982d = kaVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str = (String) obj;
        ka kaVar = this.f106982d;
        zd2.v0 v0Var = (zd2.v0) kaVar.P0(zd2.v0.class);
        if (!v0Var.Q4() && v0Var.Y3()) {
            ((zd2.v0) kaVar.P0(zd2.v0.class)).k4();
            ah0.v.V(new ea(kaVar, str));
        }
        return oh5.f0.f319900a;
    }
}

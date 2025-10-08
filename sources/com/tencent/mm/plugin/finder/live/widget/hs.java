package com.tencent.mm.plugin.finder.live.widget;

import wq4.to1;

/* loaded from: classes.dex */
public final class hs extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f112002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ to1 f112003e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs(zs zsVar, to1 to1Var) {
        super(0);
        this.f112002d = zsVar;
        this.f112003e = to1Var;
    }

    @Override // di5.a
    public Object invoke() {
        zs zsVar = this.f112002d;
        kotlinx.coroutines.x0 x0Var = zsVar.E;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new gs(zsVar, this.f112003e, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}

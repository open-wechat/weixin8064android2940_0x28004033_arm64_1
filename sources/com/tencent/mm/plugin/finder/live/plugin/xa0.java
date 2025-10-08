package com.tencent.mm.plugin.finder.live.plugin;

import wq4.tx3;

/* loaded from: classes3.dex */
public final class xa0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tx3 f108967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ za0 f108968e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vo2.d f108969f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa0(tx3 tx3Var, za0 za0Var, vo2.d dVar) {
        super(1);
        this.f108967d = tx3Var;
        this.f108968e = za0Var;
        this.f108969f = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ah0.v.V(new wa0(this.f108967d, ((Boolean) obj).booleanValue(), this.f108968e, this.f108969f));
        return oh5.f0.f319900a;
    }
}

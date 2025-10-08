package com.tencent.mm.plugin.finder.live.plugin;

import wq4.tx3;

/* loaded from: classes3.dex */
public final class aa0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f105957d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tx3 f105958e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa0(za0 za0Var, tx3 tx3Var) {
        super(0);
        this.f105957d = za0Var;
        this.f105958e = tx3Var;
    }

    @Override // di5.a
    public Object invoke() {
        za0 za0Var = this.f105957d;
        vo2.d dVar = (vo2.d) za0Var.P0(vo2.d.class);
        tx3 tx3Var = this.f105958e;
        if (dVar.C3(tx3Var != null ? tx3Var.getString(1) : null, 0)) {
            za0Var.K1(tx3Var);
        }
        return oh5.f0.f319900a;
    }
}

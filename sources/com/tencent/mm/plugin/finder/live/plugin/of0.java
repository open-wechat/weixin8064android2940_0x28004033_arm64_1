package com.tencent.mm.plugin.finder.live.plugin;

import wq4.zx2;

/* loaded from: classes3.dex */
public final class of0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uf0 f107725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zx2 f107726e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of0(uf0 uf0Var, zx2 zx2Var) {
        super(1);
        this.f107725d = uf0Var;
        this.f107726e = zx2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zx2 zx2Var = this.f107726e;
        uf0 uf0Var = this.f107725d;
        if (zBooleanValue) {
            uf0.s1(uf0Var, zx2Var, true);
            uf0Var.u1(true, zx2Var);
        } else {
            uf0.s1(uf0Var, zx2Var, false);
            uf0Var.u1(false, zx2Var);
        }
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.live.view;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f110136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f110137e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(int i16, k0 k0Var) {
        super(0);
        this.f110136d = i16;
        this.f110137e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        k0.Companion.getClass();
        String str = k0.TAG;
        StringBuilder sb6 = new StringBuilder("handleRecvLuckyMoneyErr errCode:");
        int i16 = this.f110136d;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        k0 k0Var = this.f110137e;
        if (i16 == 1) {
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_FINDER_BOTTOM_TIP_SCENE", 1);
            k0Var.statusChange(aj0.b.M3, bundle);
        } else if (i16 == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("PARAM_FINDER_BOTTOM_TIP_SCENE", 2);
            k0Var.statusChange(aj0.b.M3, bundle2);
        }
        return oh5.f0.f319900a;
    }
}

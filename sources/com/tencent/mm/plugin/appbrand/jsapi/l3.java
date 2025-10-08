package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;

/* loaded from: classes4.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ int f76569d;

    /* renamed from: e */
    public final /* synthetic */ Activity f76570e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(int i16, Activity activity) {
        super(0);
        this.f76569d = i16;
        this.f76570e = activity;
    }

    @Override // di5.a
    public Object invoke() {
        r02.e eVar = (r02.e) bv4.n0.c(r02.e.class);
        int i16 = this.f76569d;
        Activity activity = this.f76570e;
        i3 i3Var = new i3();
        j3 j3Var = j3.f76533d;
        k3 k3Var = new k3(activity);
        ((a00.e) eVar).getClass();
        com.tencent.mm.plugin.fav.ui.o1.f(-1, i16, 6, activity, null, i3Var, j3Var, k3Var);
        return oh5.f0.f319900a;
    }
}

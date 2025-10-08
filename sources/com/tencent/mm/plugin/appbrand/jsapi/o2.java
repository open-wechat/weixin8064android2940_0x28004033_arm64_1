package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;

/* loaded from: classes4.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f77581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f77582e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(int i16, Activity activity) {
        super(0);
        this.f77581d = i16;
        this.f77582e = activity;
    }

    @Override // di5.a
    public Object invoke() {
        r02.e eVar = (r02.e) bv4.n0.c(r02.e.class);
        int i16 = this.f77581d;
        Activity activity = this.f77582e;
        l2 l2Var = new l2();
        m2 m2Var = m2.f76768d;
        n2 n2Var = new n2(activity);
        ((a00.e) eVar).getClass();
        com.tencent.mm.plugin.fav.ui.o1.f(-1, i16, 6, activity, null, l2Var, m2Var, n2Var);
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;

/* loaded from: classes4.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f76448e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(int i16, Activity activity) {
        super(0);
        this.f76447d = i16;
        this.f76448e = activity;
    }

    @Override // di5.a
    public Object invoke() {
        r02.e eVar = (r02.e) bv4.n0.c(r02.e.class);
        int i16 = this.f76447d;
        Activity activity = this.f76448e;
        d2 d2Var = new d2();
        e2 e2Var = e2.f76029d;
        f2 f2Var = new f2(activity);
        ((a00.e) eVar).getClass();
        com.tencent.mm.plugin.fav.ui.o1.f(-1, i16, 6, activity, null, d2Var, e2Var, f2Var);
        return oh5.f0.f319900a;
    }
}

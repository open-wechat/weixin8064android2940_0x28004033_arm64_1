package com.tencent.mm.feature.performance;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes10.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i3 f63643d = new i3();

    public i3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        xg.f0 f0Var;
        wg.u uVarE = nh.d.e();
        if (uVarE == null || (f0Var = uVarE.f391888h) == null) {
            return new Handler(Looper.getMainLooper());
        }
        Handler handler = f0Var.f423266f;
        kotlin.jvm.internal.o.f(handler, "getHandler(...)");
        return handler;
    }
}

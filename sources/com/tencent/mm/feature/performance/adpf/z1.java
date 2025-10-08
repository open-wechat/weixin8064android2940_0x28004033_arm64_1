package com.tencent.mm.feature.performance.adpf;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes10.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final z1 f63577d = new z1();

    public z1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Looper mainLooper;
        xg.f0 f0Var;
        Handler handler;
        wg.u uVarE = nh.d.e();
        if (uVarE == null || (f0Var = uVarE.f391888h) == null || (handler = f0Var.f423266f) == null || (mainLooper = handler.getLooper()) == null) {
            mainLooper = Looper.getMainLooper();
        }
        return new Handler(mainLooper);
    }
}

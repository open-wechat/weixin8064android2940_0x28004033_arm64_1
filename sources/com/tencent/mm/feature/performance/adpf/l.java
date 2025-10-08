package com.tencent.mm.feature.performance.adpf;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes10.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f63497d;

    public l(s sVar) {
        this.f63497d = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xg.f0 f0Var;
        Handler handler;
        s sVar = this.f63497d;
        Handler handler2 = sVar.f63534f;
        if (handler2 == null) {
            wg.u uVarE = nh.d.e();
            Handler handler3 = null;
            Looper looper = (uVarE == null || (f0Var = uVarE.f391888h) == null || (handler = f0Var.f423266f) == null) ? null : handler.getLooper();
            if (looper != null) {
                handler3 = new Handler(looper);
                sVar.f63534f = handler3;
            }
            handler2 = handler3;
        }
        if (handler2 != null) {
            handler2.post((p) ((oh5.n) sVar.f63536h).getValue());
        }
    }
}

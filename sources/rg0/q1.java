package rg0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.app.f6;
import com.tencent.mm.app.g6;

/* loaded from: classes11.dex */
public class q1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f345573a;

    public q1(z1 z1Var) {
        this.f345573a = z1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        bv4.n0.b("calling preloadServicesWithOnSplashMode()");
        g6 g6Var = g6.INSTANCE;
        g6Var.h(f6.UNTIL_PRELOAD_ON_SPLASH_BEGIN);
        bv4.y yVar = bv4.n0.f18399b;
        cv4.a aVar = cv4.a.ON_SPLASH;
        yVar.getClass();
        bv4.n0.a(new zq.e(((zq.c) zq.g.f(bv4.w.class)).all(), new com.tencent.mm.app.p0((com.tencent.mm.app.q0) yVar, aVar)), bv4.r.INITIALIZED, true, false);
        g6Var.h(f6.UNTIL_PRELOAD_ON_SPLASH_END);
        z1 z1Var = this.f345573a;
        v1 v1Var = z1Var.f345605f;
        if (v1Var != null) {
            new Handler(Looper.getMainLooper()).post(new com.tencent.mm.legacy.app.b0((com.tencent.mm.legacy.app.k0) v1Var));
            z1Var.f345605f = null;
        }
        return null;
    }
}

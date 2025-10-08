package cz;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f206920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206921e;

    public d0(f0 f0Var, int i16) {
        this.f206920d = f0Var;
        this.f206921e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = this.f206920d;
        f0Var.f206929e = false;
        h0 h0Var = f0Var.f206933i;
        if (h0Var != null) {
            m2.j("EcsWeShopMonitor", "onEndErrorLoad, identifier: " + this.f206921e + ", cost: " + (SystemClock.elapsedRealtime() - h0Var.f206943d), null);
        }
    }
}

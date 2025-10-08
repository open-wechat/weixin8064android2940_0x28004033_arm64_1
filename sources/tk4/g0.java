package tk4;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365244d;

    public g0(z0 z0Var) {
        this.f365244d = z0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z0 z0Var = this.f365244d;
        z0Var.getClass();
        m2.j(z0Var.x(), "handler(%s) handlePluginDestroy", z0Var.q());
        z0Var.K();
        Surface surface = z0Var.f365314m;
        if (surface != null) {
            surface.release();
            z0Var.f365314m = null;
        }
    }
}

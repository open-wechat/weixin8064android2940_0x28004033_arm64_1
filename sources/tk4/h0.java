package tk4;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Surface f365248e;

    public h0(z0 z0Var, Surface surface) {
        this.f365247d = z0Var;
        this.f365248e = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z0 z0Var = this.f365247d;
        m2.j(z0Var.x(), "handler(%s) handlePluginReady", z0Var.q());
        z0Var.f365317p = false;
        z0Var.f365319q = false;
        z0Var.f365320r = false;
        z0Var.f365324v = false;
        Surface surface = this.f365248e;
        z0Var.f365314m = surface;
        if (z0Var.f365315n != null) {
            m2.j(z0Var.x(), "handlePluginReady, setSurface:%s", surface);
            try {
                m71.e eVar = z0Var.f365315n;
                if (eVar != null) {
                    eVar.setSurface(z0Var.f365314m);
                }
            } catch (Exception e16) {
                m2.e(z0Var.x(), "handlePluginReady, setSurface:ex " + e16.getMessage(), null);
            }
        }
    }
}

package f74;

import android.os.Bundle;
import vj.i9;

/* loaded from: classes9.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f226750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f226751e;

    public i1(Boolean bool, long j16) {
        this.f226750d = bool;
        this.f226751e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("destroyAndReopenTingMiniProgram paused: ");
        Boolean bool = this.f226750d;
        sb6.append(bool);
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", sb6.toString(), null);
        if (bool == null || bool.booleanValue()) {
            return;
        }
        gi1.b bVarMa = ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).ma();
        ((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).K(true);
        wt.z zVar = (wt.z) bv4.n0.c(wt.z.class);
        Bundle bundle = new Bundle();
        bundle.putInt("key_enter_scene", (int) this.f226751e);
        ((vt.b) zVar).k7(1, bVarMa, 0, bundle, null);
    }
}

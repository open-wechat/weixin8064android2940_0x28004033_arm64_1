package kf1;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import f74.u7;
import vj.i9;

/* loaded from: classes9.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f289091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f289092e;

    public v(Boolean bool, long j16) {
        this.f289091d = bool;
        this.f289092e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("destroyAndReopenTingMiniProgram paused: ");
        Boolean bool = this.f289091d;
        sb6.append(bool);
        m2.j("FlutterBizAudioInteractPlugin", sb6.toString(), null);
        if (bool == null || bool.booleanValue()) {
            return;
        }
        gi1.b bVarMa = ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).ma();
        ((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).K(true);
        wt.z zVar = (wt.z) bv4.n0.c(wt.z.class);
        Bundle bundle = new Bundle();
        bundle.putInt("key_enter_scene", (int) this.f289092e);
        ((vt.b) zVar).k7(1, bVarMa, 0, bundle, null);
    }
}

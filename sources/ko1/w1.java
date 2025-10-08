package ko1;

import android.os.CancellationSignal;

/* loaded from: classes8.dex */
public final class w1 implements CancellationSignal.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public static final w1 f292507a = new w1();

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        ((com.tencent.mm.plugin.appbrand.j0) ((yr.k3) bv4.n0.c(yr.k3.class))).aa("ACTION_PACKAGE_CALCULATE", true);
    }
}

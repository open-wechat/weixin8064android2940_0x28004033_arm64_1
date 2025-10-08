package xd;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class k0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m0 f422551d;

    public k0(m0 m0Var) {
        this.f422551d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f422551d) {
            if (this.f422551d.f422554a != null) {
                m2.j("Luggage.UdpNativeInstallHelper", "DestroyTask destoryUdp", null);
                this.f422551d.f422554a.destoryUdp();
                this.f422551d.f422554a = null;
            } else {
                m2.j("Luggage.UdpNativeInstallHelper", "DestroyTask udpNative is null", null);
            }
        }
    }
}

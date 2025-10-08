package xd;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g0 f422536d;

    public e0(g0 g0Var) {
        this.f422536d = g0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f422536d) {
            if (this.f422536d.f422539a != null) {
                m2.j("Luggage.TcpNativeInstallHelper", "DestroyTask destoryTcp", null);
                this.f422536d.f422539a.destoryTcp();
                this.f422536d.f422539a = null;
            } else {
                m2.j("Luggage.TcpNativeInstallHelper", "DestroyTask tcpNative is null", null);
            }
        }
    }
}

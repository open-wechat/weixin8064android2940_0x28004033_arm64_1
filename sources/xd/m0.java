package xd;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udp.libmmudp.UdpNative;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    public UdpNative f422554a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f422555b = true;

    /* renamed from: c, reason: collision with root package name */
    public final l0 f422556c = new l0(this, new k0(this));

    public void a(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        m2.j("Luggage.UdpNativeInstallHelper", "createUdpBinding", null);
        if (tVar == null) {
            m2.e("Luggage.UdpNativeInstallHelper", "createUdpBinding jsruntime is null", null);
            return;
        }
        com.tencent.mm.udp.libmmudp.c.f184868a.loadLibrary("mmudp");
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class);
        if (f0Var == null) {
            m2.e("Luggage.UdpNativeInstallHelper", "createUdpBinding jsThreadHandler is null", null);
            return;
        }
        a0 a0Var = (a0) bv4.n0.c(a0.class);
        if (a0Var != null) {
            boolean zAa = ((u51.g0) a0Var).aa();
            this.f422555b = zAa;
            m2.j("Luggage.UdpNativeInstallHelper", "createUdpBinding xLibUVSwitch:%b ", Boolean.valueOf(zAa));
        }
        f0Var.v0(new j0(this, tVar, new i0(this, new WeakReference(f0Var))));
    }

    public void b(com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        m2.j("Luggage.UdpNativeInstallHelper", "destroyUdpBinding", null);
        if (tVar == null) {
            m2.e("Luggage.UdpNativeInstallHelper", "destroyUdpBinding jsruntime is null", null);
        } else {
            ((com.tencent.mm.plugin.appbrand.jsruntime.y) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class)).r(this.f422556c);
        }
    }
}

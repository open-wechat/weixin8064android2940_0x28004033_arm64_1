package xd;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.tcp.libmmtcp.TcpNative;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    public TcpNative f422539a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f422540b = true;

    /* renamed from: c, reason: collision with root package name */
    public final f0 f422541c = new f0(this, new e0(this));

    public void a(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        m2.j("Luggage.TcpNativeInstallHelper", "createTcpBinding", null);
        if (tVar == null) {
            m2.e("Luggage.TcpNativeInstallHelper", "createTcpBinding jsruntime is null", null);
            return;
        }
        com.tencent.mm.tcp.libmmtcp.c.f184832a.loadLibrary("mmtcp");
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class);
        if (f0Var == null) {
            m2.e("Luggage.TcpNativeInstallHelper", "createTcpBinding jsThreadHandler is null", null);
            return;
        }
        a0 a0Var = (a0) bv4.n0.c(a0.class);
        if (a0Var != null) {
            boolean zAa = ((u51.g0) a0Var).aa();
            this.f422540b = zAa;
            m2.j("Luggage.TcpNativeInstallHelper", "createTcpBinding xLibUVSwitch:%b ", Boolean.valueOf(zAa));
        }
        f0Var.v0(new d0(this, tVar, new c0(this, new WeakReference(f0Var))));
    }

    public void b(com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        m2.j("Luggage.TcpNativeInstallHelper", "destroyTcpBinding", null);
        if (tVar == null) {
            m2.e("Luggage.TcpNativeInstallHelper", "destroyTcpBinding jsruntime is null", null);
        } else {
            ((com.tencent.mm.plugin.appbrand.jsruntime.y) tVar.r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class)).r(this.f422541c);
        }
    }
}

package xd;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udp.libmmudp.UdpNative;

/* loaded from: classes8.dex */
public class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f422547d;

    /* renamed from: e */
    public final /* synthetic */ UdpNative.NativeCallBackInterface f422548e;

    /* renamed from: f */
    public final /* synthetic */ m0 f422549f;

    public j0(m0 m0Var, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, UdpNative.NativeCallBackInterface nativeCallBackInterface) {
        this.f422549f = m0Var;
        this.f422547d = tVar;
        this.f422548e = nativeCallBackInterface;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("Luggage.UdpNativeInstallHelper", "createUdpBinding InitCallBack ", null);
        m0 m0Var = this.f422549f;
        if (m0Var.f422554a != null) {
            m2.j("Luggage.UdpNativeInstallHelper", "createUdpBinding udpNative != null", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) this.f422547d.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
        if (l0Var == null) {
            m2.e("Luggage.UdpNativeInstallHelper", "createUdpBinding v8Addon is null", null);
            return;
        }
        if (m0Var.f422555b) {
            m0Var.f422554a = new UdpNative(l0Var.Q(), l0Var.L(), l0Var.B());
        } else {
            m0Var.f422554a = new UdpNative(l0Var.Q(), l0Var.L(), 0L);
        }
        m2.j("Luggage.UdpNativeInstallHelper", "createUdpBinding InitCallBack ret:%d", Integer.valueOf(m0Var.f422554a.setCallBack(this.f422548e)));
    }
}

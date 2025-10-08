package xd;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.tcp.libmmtcp.TcpNative;

/* loaded from: classes8.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f422530d;

    /* renamed from: e */
    public final /* synthetic */ TcpNative.NativeCallBackInterface f422531e;

    /* renamed from: f */
    public final /* synthetic */ g0 f422532f;

    public d0(g0 g0Var, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, TcpNative.NativeCallBackInterface nativeCallBackInterface) {
        this.f422532f = g0Var;
        this.f422530d = tVar;
        this.f422531e = nativeCallBackInterface;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("Luggage.TcpNativeInstallHelper", "createTcpBinding InitCallBack ", null);
        g0 g0Var = this.f422532f;
        if (g0Var.f422539a != null) {
            m2.j("Luggage.TcpNativeInstallHelper", "createTcpBinding tcpNative != null", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) this.f422530d.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
        if (l0Var == null) {
            m2.e("Luggage.TcpNativeInstallHelper", "createTcpBinding v8Addon is null", null);
            return;
        }
        if (g0Var.f422540b) {
            g0Var.f422539a = new TcpNative(l0Var.Q(), l0Var.L(), l0Var.B());
        } else {
            g0Var.f422539a = new TcpNative(l0Var.Q(), l0Var.L(), 0L);
        }
        m2.j("Luggage.TcpNativeInstallHelper", "createTcpBinding InitCallBack ret:%d", Integer.valueOf(g0Var.f422539a.setCallBack(this.f422531e)));
    }
}

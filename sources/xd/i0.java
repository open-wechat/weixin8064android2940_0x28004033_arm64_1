package xd;

import com.tencent.mm.udp.libmmudp.UdpNative;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class i0 implements UdpNative.NativeCallBackInterface {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f422545a;

    /* renamed from: b */
    public final /* synthetic */ m0 f422546b;

    public i0(m0 m0Var, WeakReference weakReference) {
        this.f422546b = m0Var;
        this.f422545a = weakReference;
    }

    @Override // com.tencent.mm.udp.libmmudp.UdpNative.NativeCallBackInterface
    public void onCallBack(long j16, String str) {
        ((com.tencent.mm.plugin.appbrand.jsruntime.f0) this.f422545a.get()).post(new h0(this, str, j16));
    }
}

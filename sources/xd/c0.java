package xd;

import com.tencent.mm.tcp.libmmtcp.TcpNative;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class c0 implements TcpNative.NativeCallBackInterface {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f422525a;

    /* renamed from: b */
    public final /* synthetic */ g0 f422526b;

    public c0(g0 g0Var, WeakReference weakReference) {
        this.f422526b = g0Var;
        this.f422525a = weakReference;
    }

    @Override // com.tencent.mm.tcp.libmmtcp.TcpNative.NativeCallBackInterface
    public void onCallBack(long j16, String str) {
        ((com.tencent.mm.plugin.appbrand.jsruntime.f0) this.f422525a.get()).post(new b0(this, str, j16));
    }
}

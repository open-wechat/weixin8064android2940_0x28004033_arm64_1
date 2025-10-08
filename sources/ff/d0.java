package ff;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f228480a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l61.i f228481b;

    public d0(e0 e0Var, l61.i iVar) {
        this.f228480a = e0Var;
        this.f228481b = iVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        l61.i iVar = this.f228481b;
        e0 e0Var = this.f228480a;
        m2.j("MicroMsg.AppBrand.LivePusherOriginVideoContainer", "getVideoPositionAsync, value: " + str, null);
        try {
            i0 i0Var = e0Var.f228484a;
            lf0.g gVar = new lf0.g(str);
            i0Var.N = zc1.z.c(gVar.optInt("x", i0Var.N));
            i0Var.P = zc1.z.c(gVar.optInt("y", i0Var.P));
            i0Var.x();
            i0 i0Var2 = e0Var.f228484a;
            iVar.a(i0Var2.N, i0Var2.P);
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.LivePusherOriginVideoContainer", "getVideoPositionAsync, updatePosition fail since " + e16, null);
            i0 i0Var3 = e0Var.f228484a;
            iVar.a(i0Var3.N, i0Var3.P);
        }
    }
}

package xd;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;

/* loaded from: classes8.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f422601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f422602e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(androidx.lifecycle.y yVar, a1 a1Var) {
        super(0);
        this.f422601d = yVar;
        this.f422602e = a1Var;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.o lifecycle = this.f422601d.getLifecycle();
        final a1 a1Var = this.f422602e;
        lifecycle.a(new androidx.lifecycle.x() { // from class: com.tencent.luggage.sdk.jsapi.component.network.WssNativeFixLeak$ProxyReportListener$injectAppRuntimeLifecycleOwner$1$1
            @l0(m.ON_DESTROY)
            public final void onDestroyed() {
                a1Var.f422518a = null;
            }
        });
        return oh5.f0.f319900a;
    }
}

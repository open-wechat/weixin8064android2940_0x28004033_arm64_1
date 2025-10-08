package xd;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;

/* loaded from: classes8.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f422527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f422528e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(androidx.lifecycle.y yVar, d1 d1Var) {
        super(0);
        this.f422527d = yVar;
        this.f422528e = d1Var;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.o lifecycle = this.f422527d.getLifecycle();
        final d1 d1Var = this.f422528e;
        lifecycle.a(new androidx.lifecycle.x() { // from class: com.tencent.luggage.sdk.jsapi.component.network.WssNativeFixLeak$ProxySocketListener$injectAppRuntimeLifecycleOwner$1$1
            @l0(m.ON_DESTROY)
            public final void onDestroyed() {
                d1Var.f422533a = null;
            }
        });
        return oh5.f0.f319900a;
    }
}

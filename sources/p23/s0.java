package p23;

import com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding;
import com.tencent.mm.plugin.appbrand.jsapi.se;
import q23.h1;

/* loaded from: classes8.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a1 f323902d;

    /* renamed from: e */
    public final /* synthetic */ int f323903e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(a1 a1Var, int i16) {
        super(1);
        this.f323902d = a1Var;
        this.f323903e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l23.a0 result = (l23.a0) obj;
        kotlin.jvm.internal.o.g(result, "result");
        h1 h1Var = this.f323902d.f323783f;
        if (h1Var == null) {
            kotlin.jvm.internal.o.o("server");
            throw null;
        }
        String strA = result.a();
        AppBrandJsBridgeBinding appBrandJsBridgeBinding = h1Var.f332566q;
        if (appBrandJsBridgeBinding == null) {
            kotlin.jvm.internal.o.o("jsBridge");
            throw null;
        }
        appBrandJsBridgeBinding.invokeCallbackHandler(this.f323903e, strA, se.b(null));
        return oh5.f0.f319900a;
    }
}

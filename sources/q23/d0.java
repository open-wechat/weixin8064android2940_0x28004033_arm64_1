package q23;

import com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding;
import com.tencent.mm.plugin.appbrand.jsapi.se;

/* loaded from: classes8.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f332582e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(b1 b1Var, int i16) {
        super(1);
        this.f332581d = b1Var;
        this.f332582e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l23.a0 res = (l23.a0) obj;
        kotlin.jvm.internal.o.g(res, "res");
        AppBrandJsBridgeBinding appBrandJsBridgeBinding = this.f332581d.f332566q;
        if (appBrandJsBridgeBinding == null) {
            kotlin.jvm.internal.o.o("jsBridge");
            throw null;
        }
        appBrandJsBridgeBinding.invokeCallbackHandler(this.f332582e, res.a(), se.b(null));
        return oh5.f0.f319900a;
    }
}

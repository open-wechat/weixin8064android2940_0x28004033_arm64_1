package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.pigeon.brand_service.BrandServiceCallbackApi;

/* loaded from: classes12.dex */
public final class k3 implements ht4.x0 {

    /* renamed from: d */
    public final /* synthetic */ FlutterBrandEcsPlugin f255960d;

    public k3(FlutterBrandEcsPlugin flutterBrandEcsPlugin) {
        this.f255960d = flutterBrandEcsPlugin;
    }

    @Override // ht4.x0
    public final void g(int i16, ht4.y0 y0Var, Object obj) {
        BrandServiceCallbackApi brandServiceCallbackApi;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        if (!xn.a.b(xu.a.f427629b, str)) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            if (((d3VarN == null || d3VarN.p2()) ? false : true) || (brandServiceCallbackApi = this.f255960d.f62088f) == null) {
                return;
            }
            brandServiceCallbackApi.onConversationChange(j3.f255953d);
        }
    }
}

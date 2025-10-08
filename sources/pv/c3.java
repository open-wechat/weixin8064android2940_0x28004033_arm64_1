package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz.BizPersonalCenterNativeToFlutterApi;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class c3 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ FlutterBizPlugin f330847d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f330848e;

    public c3(FlutterBizPlugin flutterBizPlugin, WeakReference weakReference) {
        this.f330847d = flutterBizPlugin;
        this.f330848e = weakReference;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Integer numValueOf = n1Var != null ? Integer.valueOf(n1Var.getType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 385) {
            rg0.j1.d().s(385, this);
            ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).getClass();
            boolean zY = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().y();
            com.tencent.mm.sdk.platformtools.m2.j(this.f330847d.f62144d, "onSceneEnd: %s, %s, %s, unReg: %s", numValueOf, Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(zY));
            BizPersonalCenterNativeToFlutterApi bizPersonalCenterNativeToFlutterApi = (BizPersonalCenterNativeToFlutterApi) this.f330848e.get();
            if (bizPersonalCenterNativeToFlutterApi != null) {
                bizPersonalCenterNativeToFlutterApi.showRegisterPage(!zY, b3.f330839d);
            }
        }
    }
}

package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;

/* loaded from: classes12.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FlutterBrandEcsPlugin f256051d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(FlutterBrandEcsPlugin flutterBrandEcsPlugin) {
        super(0);
        this.f256051d = flutterBrandEcsPlugin;
    }

    @Override // di5.a
    public Object invoke() {
        FlutterBrandEcsPlugin flutterBrandEcsPlugin = this.f256051d;
        com.tencent.mm.sdk.platformtools.m2.j(flutterBrandEcsPlugin.f62086d, "onScreenShot", null);
        BizBaseCallbackApi bizBaseCallbackApi = flutterBrandEcsPlugin.f62087e;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onBizPageScreenShot(r3.f256045d);
        }
        return oh5.f0.f319900a;
    }
}

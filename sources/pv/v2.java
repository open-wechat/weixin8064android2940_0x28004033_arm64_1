package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;

/* loaded from: classes12.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FlutterBizPlugin f331015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(FlutterBizPlugin flutterBizPlugin) {
        super(0);
        this.f331015d = flutterBizPlugin;
    }

    @Override // di5.a
    public Object invoke() {
        FlutterBizPlugin flutterBizPlugin = this.f331015d;
        com.tencent.mm.sdk.platformtools.m2.j(flutterBizPlugin.f62144d, "onScreenShot", null);
        BizBaseCallbackApi bizBaseCallbackApi = flutterBizPlugin.f62145e;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onBizPageScreenShot(u2.f331008d);
        }
        return oh5.f0.f319900a;
    }
}

package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.BizNotifyEventType;
import com.tencent.pigeon.biz_base.BizNotifyInfo;

/* loaded from: classes12.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBrandEcsPlugin f256050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(FlutterBrandEcsPlugin flutterBrandEcsPlugin) {
        super(0);
        this.f256050d = flutterBrandEcsPlugin;
    }

    @Override // di5.a
    public Object invoke() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f256050d.f62087e;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onDataChange(new BizNotifyInfo(Long.valueOf(BizNotifyEventType.EVENT_TYPE_UPDATE.ordinal()), null, null, null, 14, null), r2.f256044d);
        }
        return oh5.f0.f319900a;
    }
}

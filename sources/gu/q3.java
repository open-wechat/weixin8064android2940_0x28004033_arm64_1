package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.BizNotifyEventType;
import com.tencent.pigeon.biz_base.BizNotifyInfo;

/* loaded from: classes12.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FlutterBrandEcsPlugin f256010d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f256011e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(FlutterBrandEcsPlugin flutterBrandEcsPlugin, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f256010d = flutterBrandEcsPlugin;
        this.f256011e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f256010d.f62087e;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onDataChange(new BizNotifyInfo(Long.valueOf(BizNotifyEventType.EVENT_TYPE_UPDATE.ordinal()), null, null, (String) this.f256011e.f292782d, 6, null), p3.f256001d);
        }
        return oh5.f0.f319900a;
    }
}

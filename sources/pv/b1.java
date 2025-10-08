package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.BizNotifyEventType;
import com.tencent.pigeon.biz_base.BizNotifyInfo;

/* loaded from: classes12.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBizPlugin f330836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(FlutterBizPlugin flutterBizPlugin) {
        super(0);
        this.f330836d = flutterBizPlugin;
    }

    @Override // di5.a
    public Object invoke() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f330836d.f62145e;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onDataChange(new BizNotifyInfo(Long.valueOf(BizNotifyEventType.EVENT_TYPE_UPDATE.ordinal()), null, null, null, 14, null), a1.f330827d);
        }
        return oh5.f0.f319900a;
    }
}

package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.BizNotifyEventType;
import com.tencent.pigeon.biz_base.BizNotifyInfo;

/* loaded from: classes12.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FlutterBizPlugin f331001d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f331002e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(FlutterBizPlugin flutterBizPlugin, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f331001d = flutterBizPlugin;
        this.f331002e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f331001d.f62145e;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onDataChange(new BizNotifyInfo(Long.valueOf(BizNotifyEventType.EVENT_TYPE_UPDATE.ordinal()), null, null, (String) this.f331002e.f292782d, 6, null), s2.f330993d);
        }
        return oh5.f0.f319900a;
    }
}

package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.BizNotifyEventType;
import com.tencent.pigeon.biz_base.BizNotifyInfo;

/* loaded from: classes12.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBrandEcsPlugin f255963d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(FlutterBrandEcsPlugin flutterBrandEcsPlugin) {
        super(0);
        this.f255963d = flutterBrandEcsPlugin;
    }

    @Override // di5.a
    public Object invoke() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f255963d.f62087e;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onDataChange(new BizNotifyInfo(Long.valueOf(BizNotifyEventType.EVENT_TYPE_UPDATE.ordinal()), null, null, null, 14, null), k2.f255959d);
        }
        return oh5.f0.f319900a;
    }
}

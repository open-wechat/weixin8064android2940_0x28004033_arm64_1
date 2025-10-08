package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.BizNotifyTipsInfo;

/* loaded from: classes12.dex */
public final class r2 implements com.tencent.mm.storage.f1 {

    /* renamed from: a */
    public final /* synthetic */ FlutterBizPlugin f330987a;

    public r2(FlutterBizPlugin flutterBizPlugin) {
        this.f330987a = flutterBizPlugin;
    }

    @Override // com.tencent.mm.storage.f1
    public final void a(Object obj, com.tencent.mm.storage.d1 d1Var) {
        BizBaseCallbackApi bizBaseCallbackApi;
        BizNotifyTipsInfo bizNotifyTipsInfoE = cv.w0.f206343a.e();
        if (bizNotifyTipsInfoE == null || (bizBaseCallbackApi = this.f330987a.f62145e) == null) {
            return;
        }
        bizBaseCallbackApi.onNotifyChange(bizNotifyTipsInfoE, q2.f330974d);
    }
}

package pv;

import android.content.Intent;
import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.mm.ui.v9;
import com.tencent.pigeon.biz.BizCallbackApi;

/* loaded from: classes12.dex */
public final class h2 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ FlutterBizPlugin f330885d;

    public h2(FlutterBizPlugin flutterBizPlugin) {
        this.f330885d = flutterBizPlugin;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        FlutterBizPlugin flutterBizPlugin = this.f330885d;
        if (i16 == flutterBizPlugin.f62151n && i17 == -1 && intent != null) {
            int intExtra = intent.getIntExtra("personalizedOperation", 0);
            BizCallbackApi bizCallbackApi = flutterBizPlugin.f62146f;
            if (bizCallbackApi != null) {
                bizCallbackApi.markPersonalizedChanged(intExtra, g2.f330877d);
            }
        }
    }
}

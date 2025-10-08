package cc;

import android.content.Context;
import com.tencent.kinda.debug.api.IKindaReloadFeatureService;
import com.tencent.kinda.framework.WxCrossServices;
import com.tencent.kinda.framework.app.SubCoreKinda;
import rd5.t0;

@cv4.b(dependencies = {IKindaReloadFeatureService.class, SubCoreKinda.class})
/* loaded from: classes10.dex */
public class y extends bv4.w {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        if (eo.h.a(23)) {
            return;
        }
        WxCrossServices.judgeReprot();
        ((t0) t0.f344539d).B(new x(this));
    }
}

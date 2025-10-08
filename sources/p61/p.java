package p61;

import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiOperateRecentUsageList$Companion$Result;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import ph5.c1;

/* loaded from: classes8.dex */
public final class p implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ c0 f324597d;

    /* renamed from: e */
    public final /* synthetic */ int f324598e;

    /* renamed from: f */
    public final /* synthetic */ q f324599f;

    public p(c0 c0Var, int i16, q qVar) {
        this.f324597d = c0Var;
        this.f324598e = i16;
        this.f324599f = qVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        JsApiOperateRecentUsageList$Companion$Result jsApiOperateRecentUsageList$Companion$Result = (JsApiOperateRecentUsageList$Companion$Result) obj;
        boolean z16 = jsApiOperateRecentUsageList$Companion$Result.f77999d;
        q qVar = this.f324599f;
        int i16 = this.f324598e;
        c0 c0Var = this.f324597d;
        l lVar = jsApiOperateRecentUsageList$Companion$Result.f78000e;
        if (z16) {
            c0Var.a(i16, qVar.r("ok", c1.h(new oh5.l(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, Integer.valueOf(lVar.f324596d)))));
            return;
        }
        String str = "fail:" + jsApiOperateRecentUsageList$Companion$Result.f78001f;
        qVar.C(str, "");
        c0Var.a(i16, qVar.r(str, c1.h(new oh5.l(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, Integer.valueOf(lVar.f324596d)))));
    }
}

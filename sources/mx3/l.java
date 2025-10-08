package mx3;

import com.tencent.mm.plugin.appbrand.service.y4;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;

/* loaded from: classes4.dex */
public class l implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdLandingPageChattingTask f307593a;

    public l(AdLandingPageChattingTask adLandingPageChattingTask) {
        this.f307593a = adLandingPageChattingTask;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(b5 b5Var) {
        SnsMethodCalculate.markStartTimeMs("onGetWeAppInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask$1");
        if (b5Var == null) {
            m2.s("MicroMsg.AdLandingPageChattingTask", "info is null, err", null);
        }
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
        this.f307593a.c();
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
        SnsMethodCalculate.markEndTimeMs("onGetWeAppInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask$1");
    }
}

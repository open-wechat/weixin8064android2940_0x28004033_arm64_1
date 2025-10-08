package cs3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q2 implements bt3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f205823a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdLandingPageChattingTask f205824b;

    public q2(Context context, AdLandingPageChattingTask adLandingPageChattingTask) {
        this.f205823a = context;
        this.f205824b = adLandingPageChattingTask;
    }

    @Override // bt3.a
    public final void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper$doEnterChatting$1$2$1");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.ServiceChat", "the result observer is called!!", null);
        ((bt3.b) this.f205823a).G3(i16);
        if (i16 == 1) {
            this.f205824b.r();
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper$doEnterChatting$1$2$1");
    }
}

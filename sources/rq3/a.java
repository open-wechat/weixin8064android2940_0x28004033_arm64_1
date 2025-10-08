package rq3;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import cw3.c0;
import pw3.l0;

@cv4.b
/* loaded from: classes4.dex */
public final class a extends w {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        SnsMethodCalculate.markStartTimeMs("onAccountInitialized", "com.tencent.mm.plugin.sns.ad.AdWrapperFeatureService");
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        m2.j("AdWrapperFeatureService", "onAccountInitialized, hash is " + hashCode(), null);
        SnsMethodCalculate.markEndTimeMs("onAccountInitialized", "com.tencent.mm.plugin.sns.ad.AdWrapperFeatureService");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        SnsMethodCalculate.markStartTimeMs("onAccountReleased", "com.tencent.mm.plugin.sns.ad.AdWrapperFeatureService");
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        m2.j("AdWrapperFeatureService", "onAccountReleased, hash is " + hashCode(), null);
        SnsMethodCalculate.markEndTimeMs("onAccountReleased", "com.tencent.mm.plugin.sns.ad.AdWrapperFeatureService");
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        c0 c0Var;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.AdWrapperFeatureService");
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        try {
            boolean z16 = true;
            if (l0.l0(iw1.c0.clicfg_sns_ad_service_created_when_wx_start, 1) != 1) {
                z16 = false;
            }
            m2.j("AdWrapperFeatureService", "onCreate, hash is " + hashCode() + ", snsAdServiceCreatedNow is " + z16, null);
            if (z16 && (c0Var = (c0) n0.c(c0.class)) != null) {
                m2.j("AdWrapperFeatureService", "init snsAdService in adWrapperFeatureService, hash is " + c0Var.hashCode(), null);
            }
        } catch (Throwable th6) {
            pw3.p.c("AdWrapperFeatureService", th6);
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.AdWrapperFeatureService");
    }
}

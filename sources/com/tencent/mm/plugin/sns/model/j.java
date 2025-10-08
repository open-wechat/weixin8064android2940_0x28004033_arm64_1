package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.jg3;

/* loaded from: classes6.dex */
public class j implements e65.f {

    /* renamed from: a */
    public final /* synthetic */ k f154553a;

    public j(k kVar) {
        this.f154553a = kVar;
    }

    @Override // e65.f
    public void a(Object obj) {
        int i16;
        byte[] byteArray;
        SnsMethodCalculate.markStartTimeMs("onTerminate", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7$1");
        jg3 jg3Var = (jg3) obj;
        SnsMethodCalculate.markStartTimeMs("onTerminate", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7$1");
        if (jg3Var == null) {
            SnsMethodCalculate.markEndTimeMs("onTerminate", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7$1");
        } else {
            try {
                i16 = jg3Var.f402354d;
                try {
                    byteArray = jg3Var.toByteArray();
                    try {
                        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "fetchQRCodeInfoMM end, ret=" + jg3Var.f402354d + ", urlType=" + jg3Var.f402357g + ", actionCode=" + jg3Var.f402356f, null);
                    } catch (Exception e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "fetchQRCodeInfoMM, exp=" + e.toString(), null);
                        k kVar = this.f154553a;
                        kVar.f154575g.CLIENT_CALL("onFetchQRCodeInfo", Long.valueOf(kVar.f154574f), Integer.valueOf(i16), 0, byteArray);
                        SnsMethodCalculate.markEndTimeMs("onTerminate", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7$1");
                        SnsMethodCalculate.markEndTimeMs("onTerminate", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7$1");
                    }
                } catch (Exception e17) {
                    e = e17;
                    byteArray = null;
                    com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "fetchQRCodeInfoMM, exp=" + e.toString(), null);
                    k kVar2 = this.f154553a;
                    kVar2.f154575g.CLIENT_CALL("onFetchQRCodeInfo", Long.valueOf(kVar2.f154574f), Integer.valueOf(i16), 0, byteArray);
                    SnsMethodCalculate.markEndTimeMs("onTerminate", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7$1");
                    SnsMethodCalculate.markEndTimeMs("onTerminate", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7$1");
                }
            } catch (Exception e18) {
                e = e18;
                i16 = -1;
            }
            k kVar22 = this.f154553a;
            kVar22.f154575g.CLIENT_CALL("onFetchQRCodeInfo", Long.valueOf(kVar22.f154574f), Integer.valueOf(i16), 0, byteArray);
            SnsMethodCalculate.markEndTimeMs("onTerminate", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7$1");
        }
        SnsMethodCalculate.markEndTimeMs("onTerminate", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7$1");
    }
}

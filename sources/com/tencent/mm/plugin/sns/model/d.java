package com.tencent.mm.plugin.sns.model;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.ci3;

/* loaded from: classes4.dex */
public class d implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f154346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154347e;

    public d(AdLandingPagesProxy adLandingPagesProxy, long j16) {
        this.f154347e = adLandingPagesProxy;
        this.f154346d = j16;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$2");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "getBtnPersonalWxUserNameMM, errType=" + i16 + ", errCode=" + i17 + ", errMsg=" + str, null);
        long j16 = this.f154346d;
        AdLandingPagesProxy adLandingPagesProxy = this.f154347e;
        if (i16 == 0 && i17 == 0) {
            ci3 ci3Var = (ci3) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
            if (ci3Var == null || TextUtils.isEmpty(ci3Var.f396430e)) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getBtnPersonalWxUserNameMM, rsp==null", null);
                adLandingPagesProxy.CLIENT_CALL("onSearchContact", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), null);
            } else {
                adLandingPagesProxy.CLIENT_CALL("onGetBtnPersonalWxUserName", Long.valueOf(j16), ci3Var.f396429d, ci3Var.f396430e);
                adLandingPagesProxy.doSearchContactMM(j16, ci3Var.f396430e);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getBtnPersonalWxUserNameMM, failed", null);
            adLandingPagesProxy.CLIENT_CALL("onSearchContact", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), null);
        }
        rg0.j1.d().s(n1Var.getType(), this);
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$2");
    }
}

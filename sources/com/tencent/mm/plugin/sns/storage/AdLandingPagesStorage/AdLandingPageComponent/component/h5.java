package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.GetHbCoverStateEvent;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.zf;

/* loaded from: classes4.dex */
public class h5 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j5 f155498a;

    public h5(j5 j5Var) {
        this.f155498a = j5Var;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp$1");
        int iIntValue = ((Integer) obj).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageGetHBCoverBtnComp", "onCallback, errType=" + i16 + ", errNo=" + i17 + ", state=" + iIntValue, null);
        if (iIntValue == 0) {
            StringBuilder sb6 = new StringBuilder();
            j5 j5Var = this.f155498a;
            sb6.append(j5Var.B.f315154t1);
            sb6.append(AdLandingPagesProxy.getInstance().getUin());
            String string = sb6.toString();
            SnsMethodCalculate.markStartTimeMs("saveString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageSp");
            if (TextUtils.isEmpty(string)) {
                SnsMethodCalculate.markEndTimeMs("saveString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageSp");
            } else {
                com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("adLandingPageSp", 0).edit().putString(string, "0").commit();
                SnsMethodCalculate.markEndTimeMs("saveString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageSp");
            }
            GetHbCoverStateEvent getHbCoverStateEvent = new GetHbCoverStateEvent();
            String str = j5Var.B.f315154t1;
            zf zfVar = getHbCoverStateEvent.f51744g;
            zfVar.f214737a = str;
            zfVar.f214738b = iIntValue;
            getHbCoverStateEvent.e();
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp$1");
    }
}

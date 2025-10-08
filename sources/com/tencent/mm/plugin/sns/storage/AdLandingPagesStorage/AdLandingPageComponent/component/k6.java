package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class k6 extends z2 implements Serializable {
    public final nx3.q B;
    public com.tencent.mm.ui.widget.dialog.r3 C;
    public String D;
    public final com.tencent.mm.plugin.sns.model.t E;

    public k6(Context context, nx3.q qVar, ViewGroup viewGroup) {
        super(context, qVar, viewGroup);
        this.E = new i6(this);
        this.B = qVar;
        this.f155650t.b("wxGroupInfo", qVar.f315210s1);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void W() {
        SnsMethodCalculate.markStartTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp");
        String strO = s().o();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strO == null) {
            strO = "";
        }
        nx3.q qVar = this.B;
        if (TextUtils.isEmpty(qVar.f315210s1)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPagePersonalProfileBtnComp", "onBtnClick, wxGroupInfo==null", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPagePersonalProfileBtnComp", "onBtnClick, btnInfo=" + qVar + ", uxinfo=" + strO, null);
            SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp");
            try {
                if (this.C == null) {
                    Context context = this.f155306d;
                    this.C = tw4.e1.P(context, "", context.getString(R.string.ggc), true, true, null);
                }
                if (!this.C.isShowing()) {
                    this.C.show();
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPagePersonalProfileBtnComp", "showLoading exp=" + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp");
            AdLandingPagesProxy.getInstance().getBtnPersonalWxUserName(strO, qVar.f315210s1, this.E);
        }
        N();
        SnsMethodCalculate.markEndTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePersonalProfileBtnComp");
    }
}

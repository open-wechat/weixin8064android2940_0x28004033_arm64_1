package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IListener;
import java.io.Serializable;
import nt0.kc;

/* loaded from: classes4.dex */
public class j5 extends z2 implements Serializable {
    public final nx3.i B;
    public boolean C;
    public final com.tencent.mm.plugin.sns.model.t D;
    public final IListener E;

    public j5(Context context, nx3.i iVar, ViewGroup viewGroup) {
        super(context, iVar, viewGroup);
        this.C = false;
        this.D = new h5(this);
        AdLandingPageGetHBCoverBtnComp$2 adLandingPageGetHBCoverBtnComp$2 = new AdLandingPageGetHBCoverBtnComp$2(this, com.tencent.mm.app.b0.f50648d);
        this.E = adLandingPageGetHBCoverBtnComp$2;
        this.B = iVar;
        adLandingPageGetHBCoverBtnComp$2.alive();
    }

    public static boolean e0(int i16) {
        SnsMethodCalculate.markStartTimeMs("isFromSourcesSupportHbCover", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
        boolean z16 = true;
        if (i16 != 1 && i16 != 16 && i16 != 2) {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageGetHBCoverBtnComp", "isFromSourcesSupportHbCover, source=" + i16 + ", ret=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("isFromSourcesSupportHbCover", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
        super.H();
        if (this.C) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageGetHBCoverBtnComp", "viewWillAppear, isClicked=true, doGetHbCoverState", null);
            this.C = false;
            AdLandingPagesProxy.getInstance().doGetHbCoverState(this.B.f315154t1, this.D);
        }
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
        super.I();
        this.E.dead();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageGetHBCoverBtnComp", "viewWillDestroy", null);
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void W() {
        SnsMethodCalculate.markStartTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
        super.W();
        this.C = true;
        SnsMethodCalculate.markEndTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
    }

    public void f0() {
        SnsMethodCalculate.markStartTimeMs("setBtnDisabled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
        this.f156137v.setEnabled(false);
        this.f156137v.setTextColor(Color.parseColor("#33000000"));
        this.f156137v.setBackgroundColor(Color.parseColor("#0d000000"));
        nr3.d4.e(this.f155306d, V(), this.f156137v);
        SnsMethodCalculate.markEndTimeMs("setBtnDisabled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
        super.j();
        if (e0(s().l())) {
            StringBuilder sb6 = new StringBuilder();
            nx3.i iVar = this.B;
            sb6.append(iVar.f315154t1);
            sb6.append(AdLandingPagesProxy.getInstance().getUin());
            String string = sb6.toString();
            SnsMethodCalculate.markStartTimeMs("getString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageSp");
            boolean z16 = false;
            String string2 = "";
            if (TextUtils.isEmpty(string)) {
                SnsMethodCalculate.markEndTimeMs("getString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageSp");
            } else {
                string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("adLandingPageSp", 0).getString(string, "");
                SnsMethodCalculate.markEndTimeMs("getString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageSp");
            }
            boolean zEquals = "0".equals(string2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageGetHBCoverBtnComp", "fillItem, hasGetHbCober=" + zEquals, null);
            if (zEquals) {
                this.f156137v.setText(iVar.f315153s1);
                f0();
            } else {
                iVar.getClass();
                SnsMethodCalculate.markStartTimeMs("isExpired", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompGetHBCoverBtnInfo");
                try {
                    long jE = kc.e() * 1000;
                    long j16 = iVar.f315155u1;
                    if (j16 > 0 && j16 < jE) {
                        z16 = true;
                    }
                    SnsMethodCalculate.markEndTimeMs("isExpired", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompGetHBCoverBtnInfo");
                } catch (Throwable unused) {
                    SnsMethodCalculate.markEndTimeMs("isExpired", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageCompGetHBCoverBtnInfo");
                }
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageGetHBCoverBtnComp", "fillItem, doGetHbCoverState", null);
                    AdLandingPagesProxy.getInstance().doGetHbCoverState(iVar.f315154t1, this.D);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageGetHBCoverBtnComp", "fillItem, from source unSupport", null);
            f0();
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageGetHBCoverBtnComp");
    }
}

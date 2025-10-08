package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public class uc implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f160694d;

    public uc(wc wcVar) {
        this.f160694d = wcVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("mmOnActivityResult", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$1$1");
        if (i17 == -1) {
            String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
            if (stringExtra == null || stringExtra.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.SnsAdNativieLandingTestUI", "mmOnActivityResult fail, toUser is null", null);
                SnsMethodCalculate.markEndTimeMs("mmOnActivityResult", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$1$1");
                return;
            }
            SnsAdNativeLandingTestUI snsAdNativeLandingTestUI = this.f160694d.f160908d;
            xp4.t3 t3Var = xp4.s3.f426108a;
            com.tencent.mm.ui.y9 controller = snsAdNativeLandingTestUI.getController();
            String string = snsAdNativeLandingTestUI.getResources().getString(R.string.f46523ya);
            tc tcVar = new tc(this, stringExtra, snsAdNativeLandingTestUI);
            ((ww.z0) t3Var).getClass();
            xp4.i1.j(controller, "test title", "http://mmsns.qpic.cn/mmsns/pUBe8EmICSCsszwvTNz7XO46mx3SDurmV95hHIeQvib0AEVBGYU02Mg/150", "test desc", null, true, string, tcVar);
        }
        SnsMethodCalculate.markEndTimeMs("mmOnActivityResult", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$1$1");
    }
}

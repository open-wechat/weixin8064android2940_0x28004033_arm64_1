package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public class bg implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cg f158151d;

    public bg(cg cgVar) {
        this.f158151d = cgVar;
    }

    @Override // a45.e
    public void K5(String str) {
        SnsMethodCalculate.markStartTimeMs("doWhenLess", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$2$1");
        SnsMethodCalculate.markEndTimeMs("doWhenLess", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$2$1");
    }

    @Override // a45.e
    public void f1(String str) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("doWhenOK", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$2$1");
        cg cgVar = this.f158151d;
        String strTrim = SnsCommentUI.K6(cgVar.f158307d).getText().toString().trim();
        SnsCommentUI snsCommentUI = cgVar.f158307d;
        SnsCommentUI.K6(snsCommentUI).setText("");
        if (strTrim.length() > 0) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
            int i16 = snsCommentUI.f157386h;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
            if (i16 == 0) {
                snsCommentUI.hideVKB();
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
                snsCommentUI.getClass();
                SnsMethodCalculate.markStartTimeMs("sendComment", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
                SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().G1(snsCommentUI.f157385g);
                if (snsInfoG1 == null) {
                    SnsMethodCalculate.markEndTimeMs("sendComment", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
                } else {
                    snsCommentUI.f157388m = true;
                    ny3.a aVar = new ny3.a();
                    aVar.i(strTrim);
                    aVar.g(0);
                    if (snsInfoG1.isExtFlag()) {
                        com.tencent.mm.plugin.sns.model.d6.m(snsInfoG1, 2, strTrim, 0L, "", false, snsCommentUI.f157387i);
                    } else {
                        com.tencent.mm.plugin.sns.model.d6.p(snsInfoG1.field_userName, 3, aVar, snsInfoG1, snsCommentUI.f157387i);
                    }
                    snsCommentUI.hideVKB();
                    snsCommentUI.f157384f = tw4.e1.P(snsCommentUI, snsCommentUI.getString(R.string.f46545yv), snsCommentUI.getString(R.string.f46524yb), true, true, new ag(snsCommentUI));
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X().f57540r = 2L;
                    SnsMethodCalculate.markEndTimeMs("sendComment", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
                }
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
            } else if (i16 == 1) {
                snsCommentUI.hideVKB();
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
                snsCommentUI.getClass();
                SnsMethodCalculate.markStartTimeMs("sendSayHi", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
                if (snsCommentUI.isFinishing()) {
                    SnsMethodCalculate.markEndTimeMs("sendSayHi", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
                } else {
                    nt0.w1.s();
                    com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(2, snsCommentUI.getContext());
                    h8Var.s(strTrim);
                    if (snsCommentUI.f157383e.getPasterLen() > dw3.a.f216871a) {
                        h8Var.t(1, 2);
                    }
                    h8Var.i();
                    snsCommentUI.setResult(-1);
                    snsCommentUI.finish();
                    SnsMethodCalculate.markEndTimeMs("sendSayHi", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
                }
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
            } else if (i16 == 2) {
                snsCommentUI.hideVKB();
                snsCommentUI.getIntent().getLongExtra("sns_id", 0L);
                snsCommentUI.getIntent().getLongExtra("action_st_time", 0L);
                snsCommentUI.getIntent().getStringExtra("sns_uxinfo");
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                snsCommentUI.getIntent().getStringExtra("sns_actionresult");
                System.currentTimeMillis();
                com.tencent.mm.plugin.sns.model.l4.vb().getClass();
                SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.newabtest.SnsAdABTestMgr");
                SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.newabtest.SnsAdABTestMgr");
                SnsMethodCalculate.markEndTimeMs("doWhenOK", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$2$1");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("doWhenOK", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$2$1");
    }

    @Override // a45.e
    public void z0(String str) {
        SnsMethodCalculate.markStartTimeMs("doWhenMore", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$2$1");
        tw4.e1.i(this.f158151d.f158307d, R.string.f49023jh1, R.string.f49024jh2);
        SnsMethodCalculate.markEndTimeMs("doWhenMore", "com.tencent.mm.plugin.sns.ui.SnsCommentUI$2$1");
    }
}

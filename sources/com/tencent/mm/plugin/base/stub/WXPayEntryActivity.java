package com.tencent.mm.plugin.base.stub;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.modelpay.PayResp;
import com.tencent.mm.opensdk.modelpay.WXJointPay;
import com.tencent.mm.pluginsdk.model.app.x4;
import com.tencent.mm.pluginsdk.model.app.z4;
import com.tencent.mm.pluginsdk.ui.AutoLoginActivity;
import com.tencent.mm.sdk.platformtools.c2;
import pb0.s3;

/* loaded from: classes9.dex */
public class WXPayEntryActivity extends AutoLoginActivity {

    /* renamed from: g, reason: collision with root package name */
    public String f88293g;

    /* renamed from: h, reason: collision with root package name */
    public z4 f88294h;

    /* renamed from: m, reason: collision with root package name */
    public int f88296m;

    /* renamed from: e, reason: collision with root package name */
    public String f88291e = null;

    /* renamed from: f, reason: collision with root package name */
    public long f88292f = 0;

    /* renamed from: i, reason: collision with root package name */
    public final x4 f88295i = new x4();

    /* renamed from: n, reason: collision with root package name */
    public boolean f88297n = true;

    /* JADX WARN: Removed duplicated region for block: B:100:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x032e  */
    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M6(com.tencent.mm.pluginsdk.ui.p r27, android.content.Intent r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1168
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.WXPayEntryActivity.M6(com.tencent.mm.pluginsdk.ui.p, android.content.Intent):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean N6(Intent intent) {
        return true;
    }

    public final String O6() {
        z4 z4Var = this.f88294h;
        return z4Var != null ? z4Var.a(this.f88291e) : this.f88291e;
    }

    public final PayReq P6() {
        PayReq jointPayReq = c2.f(getIntent().getExtras(), "_wxapi_command_type", 0) == 27 ? new WXJointPay.JointPayReq() : new PayReq();
        jointPayReq.fromBundle(c2.e(getIntent()));
        return jointPayReq;
    }

    public final void Q6(int i16) {
        PayReq payReqP6 = P6();
        PayReq.Options options = new PayReq.Options();
        options.fromBundle(c2.e(getIntent()));
        PayResp jointPayResp = c2.f(getIntent().getExtras(), "_wxapi_command_type", 0) == 27 ? new WXJointPay.JointPayResp() : new PayResp();
        jointPayResp.prepayId = payReqP6.prepayId;
        jointPayResp.extData = payReqP6.extData;
        jointPayResp.errCode = i16;
        String strL = c2.l(getIntent(), ConstantsAPI.APP_PACKAGE);
        ((s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
        com.tencent.mm.plugin.wallet_index.ui.j.a(this, strL, jointPayResp, options);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f88292f = System.currentTimeMillis();
        c2.m(getIntent(), "key_auto_login_wizard_exit", true);
        super.onCreate(bundle);
    }
}

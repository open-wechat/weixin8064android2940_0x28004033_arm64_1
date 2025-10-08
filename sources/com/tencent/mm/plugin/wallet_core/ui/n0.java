package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.webkit.ValueCallback;
import com.tencent.mm.autogen.events.WxPayPrivacyDutyResultEvent;
import dl.c30;

/* loaded from: classes6.dex */
public class n0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f170469a;

    public n0(o0 o0Var) {
        this.f170469a = o0Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShowWxPayAgreementsUI", "agree, marketingSwitchClosed = %s", str);
        boolean z16 = Boolean.parseBoolean(str);
        WxPayPrivacyDutyResultEvent wxPayPrivacyDutyResultEvent = new WxPayPrivacyDutyResultEvent();
        c30 c30Var = wxPayPrivacyDutyResultEvent.f52343g;
        c30Var.f212461a = true;
        c30Var.f212462b = z16;
        wxPayPrivacyDutyResultEvent.e();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15236, 2);
        Intent intent = new Intent();
        intent.putExtra("key_marketing_switch_closed", z16);
        o0 o0Var = this.f170469a;
        o0Var.f170512d.setResult(-1, intent);
        o0Var.f170512d.finish();
    }
}

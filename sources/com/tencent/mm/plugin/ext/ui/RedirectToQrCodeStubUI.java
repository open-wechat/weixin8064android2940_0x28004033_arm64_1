package com.tencent.mm.plugin.ext.ui;

import android.os.Bundle;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.sdk.platformtools.m2;
import dl.s3;

/* loaded from: classes6.dex */
public class RedirectToQrCodeStubUI extends HellActivity {
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.RedirectToQrCodeStubUI", "hy: start to handle qrcode string", null);
        String stringExtra = getIntent().getStringExtra("K_STR");
        int intExtra = getIntent().getIntExtra("K_TYPE", -1);
        int intExtra2 = getIntent().getIntExtra("K_VERSION", -1);
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        s3 s3Var = dealQBarStrEvent.f51426g;
        s3Var.f214054b = this;
        s3Var.f214053a = stringExtra;
        s3Var.f214055c = intExtra;
        s3Var.f214056d = intExtra2;
        s3Var.f214061i = 47;
        dealQBarStrEvent.e();
        finish();
    }
}

package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes9.dex */
public class h3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        String stringExtra = intent.getStringExtra("errmsg");
        yy0.o1.f440470t = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Shell", "tiger set tigerIDCErrMsg =%s", stringExtra);
    }
}

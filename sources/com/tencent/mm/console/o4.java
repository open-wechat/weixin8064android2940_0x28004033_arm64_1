package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes4.dex */
public class o4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        int intExtra = intent.getIntExtra("flag", 0);
        yy0.o1.f440448J = intExtra;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Shell", "dkwt shell [%d]", Integer.valueOf(intExtra));
    }
}

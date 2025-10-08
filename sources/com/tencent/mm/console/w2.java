package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes4.dex */
public class w2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        int intExtra = intent.getIntExtra("value", 0);
        boolean z16 = yy0.o1.f440449a;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Shell", "dkdnstd set Test.netDnsSimulateFault=%s", Integer.toBinaryString(intExtra));
    }
}

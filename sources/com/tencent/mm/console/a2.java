package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes6.dex */
public class a2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        int intExtra = intent.getIntExtra(oa.b.LEVEL, 0);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Shell", "kiro set Log.level=%d", Integer.valueOf(com.tencent.mm.sdk.platformtools.m2.g()));
        com.tencent.mm.sdk.platformtools.m2.f182328a = intExtra;
    }
}

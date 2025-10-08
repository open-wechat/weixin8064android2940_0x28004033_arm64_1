package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes8.dex */
public final class wf extends ag implements mq3.g {
    @Override // com.tencent.mm.plugin.appbrand.ag
    public boolean n(Intent intent, boolean z16) {
        boolean zN = super.n(intent, z16);
        boolean z17 = o(intent) == -1;
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.WxaManufacturerShortcutEntry", "invalid scene ", null);
        }
        return !z17 && zN;
    }

    @Override // com.tencent.mm.plugin.appbrand.ag
    public int o(Intent intent) {
        int intExtra = intent.getIntExtra("SCENE", -1);
        if (intExtra == 2) {
            return 1114;
        }
        return intExtra == 1 ? 1113 : -1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ag
    public void q(Context context, Intent intent, boolean z16) {
    }
}

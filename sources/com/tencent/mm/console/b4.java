package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.matrix.test.PushKillerTest;
import com.tencent.mm.opensdk.constants.ConstantsAPI;

/* loaded from: classes11.dex */
public class b4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        PushKillerTest.f64838a.getClass();
        Intent intent2 = new Intent("com.tencent.matrix.kill.lru");
        intent2.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent2, ConstantsAPI.WXApp.WXAPP_BROADCAST_PERMISSION);
    }
}

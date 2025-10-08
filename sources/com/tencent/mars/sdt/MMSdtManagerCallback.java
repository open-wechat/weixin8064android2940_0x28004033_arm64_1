package com.tencent.mars.sdt;

import com.tencent.mars.sdt.MMSdtManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class MMSdtManagerCallback implements MMSdtManager.CallBack {
    private static final String TAG = "MicroMsg.SdtManagerCallback";

    @Override // com.tencent.mars.sdt.MMSdtManager.CallBack
    public void startTraceRoute(String str) {
        m2.j(TAG, "startTraceRoute", null);
    }
}

package com.tencent.midas.proxyactivity;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.plugin.APPluginProxyActivity;

/* loaded from: classes11.dex */
public class APMidasPayProxyActivity extends APPluginProxyActivity {
    @Override // com.tencent.midas.plugin.APPluginProxyActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        APLog.i("APMidasPayProxyActivity", "onActivityResult requestCode:" + i16 + " resultCode:" + i17);
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.midas.plugin.APPluginProxyActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}

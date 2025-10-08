package com.tencent.xweb.remotedebug;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.xweb.WebView;
import gg5.w3;
import zf5.h;
import zf5.j;

/* loaded from: classes6.dex */
public class XWebRemoteDebugServiceStopReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        w3.f("XWebRemoteDebugServiceStopReceiver", "onReceive, stop remote debug service");
        h hVarB = j.b(WebView.getCurrentModuleWebCoreType());
        if (hVarB != null) {
            hVarB.invokeRuntimeChannel(80032, new Object[0]);
        } else {
            w3.g("XWebRemoteDebugServiceStopReceiver", "onReceive, current process has not init core yet");
        }
    }
}
